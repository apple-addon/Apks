package p327Pc;

import com.bumptech.glide.load.data.C16291j;
import java.io.InputStream;
import java.util.ArrayDeque;
import p183Ic.C2363h;
import p183Ic.C2364i;
import p306Oc.C4453j;
import p306Oc.C4460q;
import p306Oc.C4465v;
import p306Oc.InterfaceC4461r;
import p306Oc.InterfaceC4462s;

/* JADX INFO: renamed from: Pc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4606b implements InterfaceC4461r<C4453j, InputStream> {

    /* JADX INFO: renamed from: b */
    public static final C2363h<Integer> f15561b = C2363h.m3731a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: a */
    public final C4460q<C4453j, C4453j> f15562a;

    /* JADX INFO: renamed from: Pc.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC4462s<C4453j, InputStream> {

        /* JADX INFO: renamed from: a */
        public final C4460q<C4453j, C4453j> f15563a = new C4460q<>();

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<C4453j, InputStream> mo6762c(C4465v c4465v) {
            return new C4606b(this.f15563a);
        }
    }

    public C4606b(C4460q<C4453j, C4453j> c4460q) {
        this.f15562a = c4460q;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo6759a(C4453j c4453j) {
        return true;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a<InputStream> mo6760b(C4453j c4453j, int i10, int i11, C2364i c2364i) {
        C4453j c4453j2 = c4453j;
        C4460q<C4453j, C4453j> c4460q = this.f15562a;
        if (c4460q != null) {
            C4460q.a aVarM6789a = C4460q.a.m6789a(0, 0, c4453j2);
            Object objM24283a = c4460q.f15157a.m24283a(aVarM6789a);
            ArrayDeque arrayDeque = C4460q.a.f15158d;
            synchronized (arrayDeque) {
                arrayDeque.offer(aVarM6789a);
            }
            C4453j c4453j3 = (C4453j) objM24283a;
            if (c4453j3 == null) {
                c4460q.f15157a.m24284d(C4460q.a.m6789a(0, 0, c4453j2), c4453j2);
            } else {
                c4453j2 = c4453j3;
            }
        }
        return new InterfaceC4461r.a<>(c4453j2, new C16291j(c4453j2, ((Integer) c2364i.m3733c(f15561b)).intValue()));
    }
}
