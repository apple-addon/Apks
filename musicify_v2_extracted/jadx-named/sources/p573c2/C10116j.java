package p573c2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p593d2.C18040i;
import p593d2.C18046o;

/* JADX INFO: renamed from: c2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C10116j extends C10111e implements InterfaceC10115i {

    /* JADX INFO: renamed from: v0 */
    public C10111e[] f37111v0 = new C10111e[4];

    /* JADX INFO: renamed from: w0 */
    public int f37112w0 = 0;

    /* JADX INFO: renamed from: Z */
    public final void m14576Z(int i10, C18046o c18046o, ArrayList arrayList) {
        for (int i11 = 0; i11 < this.f37112w0; i11++) {
            C10111e c10111e = this.f37111v0[i11];
            ArrayList<C10111e> arrayList2 = c18046o.f58054a;
            if (!arrayList2.contains(c10111e)) {
                arrayList2.add(c10111e);
            }
        }
        for (int i12 = 0; i12 < this.f37112w0; i12++) {
            C18040i.m24047a(this.f37111v0[i12], i10, arrayList, c18046o);
        }
    }

    @Override // p573c2.InterfaceC10115i
    /* JADX INFO: renamed from: a */
    public final void mo14573a(C10111e c10111e) {
        if (c10111e == this || c10111e == null) {
            return;
        }
        int i10 = this.f37112w0 + 1;
        C10111e[] c10111eArr = this.f37111v0;
        if (i10 > c10111eArr.length) {
            this.f37111v0 = (C10111e[]) Arrays.copyOf(c10111eArr, c10111eArr.length * 2);
        }
        C10111e[] c10111eArr2 = this.f37111v0;
        int i11 = this.f37112w0;
        c10111eArr2[i11] = c10111e;
        this.f37112w0 = i11 + 1;
    }

    @Override // p573c2.InterfaceC10115i
    /* JADX INFO: renamed from: b */
    public final void mo14574b() {
        this.f37112w0 = 0;
        Arrays.fill(this.f37111v0, (Object) null);
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: k */
    public void mo14499k(C10111e c10111e, HashMap<C10111e, C10111e> map) {
        super.mo14499k(c10111e, map);
        C10116j c10116j = (C10116j) c10111e;
        this.f37112w0 = 0;
        int i10 = c10116j.f37112w0;
        for (int i11 = 0; i11 < i10; i11++) {
            mo14573a(map.get(c10116j.f37111v0[i11]));
        }
    }

    @Override // p573c2.InterfaceC10115i
    /* JADX INFO: renamed from: c */
    public void mo14575c() {
    }
}
