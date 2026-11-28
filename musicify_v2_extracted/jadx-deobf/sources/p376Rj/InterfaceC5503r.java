package p376Rj;

import p334Pj.EnumC4675a;
import p355Qj.InterfaceC4864g;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Rj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC5503r<T> extends InterfaceC4864g<T> {

    /* JADX INFO: renamed from: Rj.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC4864g m8119a(InterfaceC5503r interfaceC5503r, InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a, int i11) {
            if ((i11 & 1) != 0) {
                interfaceC18310e = C18311f.f58862a;
            }
            if ((i11 & 2) != 0) {
                i10 = -3;
            }
            if ((i11 & 4) != 0) {
                enumC4675a = EnumC4675a.SUSPEND;
            }
            return interfaceC5503r.mo7108c(interfaceC18310e, i10, enumC4675a);
        }
    }

    /* JADX INFO: renamed from: c */
    InterfaceC4864g<T> mo7108c(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a);
}
