package p048c2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p070d2.i;
import p070d2.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class j extends e implements i {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public e[] f36543v0 = new e[4];

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f36544w0 = 0;

    public final void Z(int i10, o oVar, ArrayList arrayList) {
        for (int i11 = 0; i11 < this.f36544w0; i11++) {
            e eVar = this.f36543v0[i11];
            ArrayList<e> arrayList2 = oVar.f56554a;
            if (!arrayList2.contains(eVar)) {
                arrayList2.add(eVar);
            }
        }
        for (int i12 = 0; i12 < this.f36544w0; i12++) {
            i.a(this.f36543v0[i12], i10, arrayList, oVar);
        }
    }

    @Override // p048c2.i
    public final void a(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i10 = this.f36544w0 + 1;
        e[] eVarArr = this.f36543v0;
        if (i10 > eVarArr.length) {
            this.f36543v0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.f36543v0;
        int i11 = this.f36544w0;
        eVarArr2[i11] = eVar;
        this.f36544w0 = i11 + 1;
    }

    @Override // p048c2.i
    public final void b() {
        this.f36544w0 = 0;
        Arrays.fill(this.f36543v0, (Object) null);
    }

    @Override // p048c2.e
    public void k(e eVar, HashMap<e, e> map) {
        super.k(eVar, map);
        j jVar = (j) eVar;
        this.f36544w0 = 0;
        int i10 = jVar.f36544w0;
        for (int i11 = 0; i11 < i10; i11++) {
            a(map.get(jVar.f36543v0[i11]));
        }
    }

    @Override // p048c2.i
    public void c() {
    }
}
