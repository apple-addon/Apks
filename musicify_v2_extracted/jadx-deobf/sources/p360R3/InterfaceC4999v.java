package p360R3;

import android.os.Handler;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import java.io.IOException;
import p112F3.InterfaceC1241C;
import p195J3.C2478R0;
import p441V3.InterfaceC7028b;
import p924w4.C24299e;
import p987z3.AbstractC25712M;
import p987z3.C25744w;

/* JADX INFO: renamed from: R3.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4999v {

    /* JADX INFO: renamed from: R3.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Object f17038a;

        /* JADX INFO: renamed from: b */
        public final int f17039b;

        /* JADX INFO: renamed from: c */
        public final int f17040c;

        /* JADX INFO: renamed from: d */
        public final long f17041d;

        /* JADX INFO: renamed from: e */
        public final int f17042e;

        public b(Object obj) {
            this(obj, -1L);
        }

        /* JADX INFO: renamed from: a */
        public final b m7292a(Object obj) {
            if (this.f17038a.equals(obj)) {
                return this;
            }
            return new b(obj, this.f17039b, this.f17040c, this.f17041d, this.f17042e);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m7293b() {
            return this.f17039b != -1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f17038a.equals(bVar.f17038a) && this.f17039b == bVar.f17039b && this.f17040c == bVar.f17040c && this.f17041d == bVar.f17041d && this.f17042e == bVar.f17042e;
        }

        public final int hashCode() {
            return ((((((((this.f17038a.hashCode() + 527) * 31) + this.f17039b) * 31) + this.f17040c) * 31) + ((int) this.f17041d)) * 31) + this.f17042e;
        }

        public b(Object obj, long j10) {
            this(obj, -1, -1, j10, -1);
        }

        public b(Object obj, long j10, int i10) {
            this(obj, -1, -1, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10, int i12) {
            this.f17038a = obj;
            this.f17039b = i10;
            this.f17040c = i11;
            this.f17041d = j10;
            this.f17042e = i12;
        }
    }

    /* JADX INFO: renamed from: R3.v$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo3597a(AbstractC4978a abstractC4978a, AbstractC25712M abstractC25712M);
    }

    /* JADX INFO: renamed from: a */
    void mo7265a(c cVar);

    /* JADX INFO: renamed from: b */
    C25744w mo7198b();

    /* JADX INFO: renamed from: c */
    void mo7266c(c cVar, InterfaceC1241C interfaceC1241C, C2478R0 c2478r0);

    /* JADX INFO: renamed from: d */
    void mo7267d(c cVar);

    /* JADX INFO: renamed from: e */
    void mo7268e(Handler handler, InterfaceC9211j interfaceC9211j);

    /* JADX INFO: renamed from: f */
    void mo7269f(InterfaceC9211j interfaceC9211j);

    /* JADX INFO: renamed from: g */
    default boolean mo7199g(C25744w c25744w) {
        return false;
    }

    /* JADX INFO: renamed from: h */
    InterfaceC4998u mo7200h(b bVar, InterfaceC7028b interfaceC7028b, long j10);

    /* JADX INFO: renamed from: j */
    void mo7202j(InterfaceC4998u interfaceC4998u);

    /* JADX INFO: renamed from: k */
    default boolean mo7260k() {
        return true;
    }

    /* JADX INFO: renamed from: l */
    default AbstractC25712M mo7261l() {
        return null;
    }

    /* JADX INFO: renamed from: m */
    void mo7270m(c cVar);

    void maybeThrowSourceInfoRefreshError() throws IOException;

    /* JADX INFO: renamed from: n */
    void mo7271n(InterfaceC5003z interfaceC5003z);

    /* JADX INFO: renamed from: o */
    void mo7272o(Handler handler, InterfaceC5003z interfaceC5003z);

    /* JADX INFO: renamed from: R3.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: b */
        InterfaceC4999v mo7224b(C25744w c25744w);

        /* JADX INFO: renamed from: d */
        default void mo7286d() {
        }

        /* JADX INFO: renamed from: a */
        default void mo7284a(C24299e c24299e) {
        }

        @Deprecated
        /* JADX INFO: renamed from: c */
        default void mo7285c(boolean z10) {
        }

        /* JADX INFO: renamed from: e */
        default void mo7287e(int i10) {
        }
    }

    /* JADX INFO: renamed from: i */
    default void mo7201i(C25744w c25744w) {
    }
}
