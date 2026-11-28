package p924w4;

import com.google.android.exoplayer2.C16311C;
import p047C3.InterfaceC0540o;
import p174I3.C2202W;
import p434Uf.AbstractC6765E;
import p987z3.C25739r;

/* JADX INFO: renamed from: w4.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC24308n {

    /* JADX INFO: renamed from: w4.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final C26279a f82060a = new C26279a();

        /* JADX INFO: renamed from: w4.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C26279a implements a {
            @Override // p924w4.InterfaceC24308n.a
            /* JADX INFO: renamed from: a */
            public final boolean mo30516a(C25739r c25739r) {
                return false;
            }

            @Override // p924w4.InterfaceC24308n.a
            /* JADX INFO: renamed from: b */
            public final int mo30517b(C25739r c25739r) {
                return 1;
            }

            @Override // p924w4.InterfaceC24308n.a
            /* JADX INFO: renamed from: c */
            public final InterfaceC24308n mo30518c(C25739r c25739r) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }
        }

        /* JADX INFO: renamed from: a */
        boolean mo30516a(C25739r c25739r);

        /* JADX INFO: renamed from: b */
        int mo30517b(C25739r c25739r);

        /* JADX INFO: renamed from: c */
        InterfaceC24308n mo30518c(C25739r c25739r);
    }

    /* JADX INFO: renamed from: w4.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c */
        public static final b f82061c = new b(C16311C.TIME_UNSET, false);

        /* JADX INFO: renamed from: a */
        public final long f82062a;

        /* JADX INFO: renamed from: b */
        public final boolean f82063b;

        public b(long j10, boolean z10) {
            this.f82062a = j10;
            this.f82063b = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    default InterfaceC24302h mo1087a(byte[] bArr, int i10, int i11) {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        mo182b(bArr, 0, i11, b.f82061c, new C2202W(aVar, 6));
        return new C24298d(aVar.m9128g());
    }

    /* JADX INFO: renamed from: b */
    void mo182b(byte[] bArr, int i10, int i11, b bVar, InterfaceC0540o<C24297c> interfaceC0540o);

    default void reset() {
    }
}
