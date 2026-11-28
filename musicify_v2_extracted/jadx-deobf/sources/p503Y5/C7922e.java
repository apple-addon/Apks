package p503Y5;

import com.apple.android.music.library3.C12947Q0;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7195e;
import p483X5.C7672k;
import p582ce.BinderC10305V;
import p708j6.InterfaceC19322h;

/* JADX INFO: renamed from: Y5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7922e implements InterfaceC19322h, InterfaceC7195e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f27109a;

    public /* synthetic */ C7922e(Object obj) {
        this.f27109a = obj;
    }

    @Override // p708j6.InterfaceC19322h
    /* JADX INFO: renamed from: a */
    public Object mo10388a(C7672k c7672k) {
        return C12947Q0.m16692v(new C7921d(((C7919b) this.f27109a).f27082g), c7672k);
    }

    @Override // p452Ve.InterfaceC7195e
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo388b(AbstractC7201k abstractC7201k) {
        ((BinderC10305V) this.f27109a).f37795f.m14797o("joinApplication", abstractC7201k);
    }
}
