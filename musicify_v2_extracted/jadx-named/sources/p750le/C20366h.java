package p750le;

import android.os.Looper;
import ne.C20856m;
import p884te.ExecutorC23326a;

/* JADX INFO: renamed from: le.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20366h<L> {

    /* JADX INFO: renamed from: a */
    public final ExecutorC23326a f66067a;

    /* JADX INFO: renamed from: b */
    public volatile Object f66068b;

    /* JADX INFO: renamed from: c */
    public volatile a f66069c;

    /* JADX INFO: renamed from: le.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<L> {

        /* JADX INFO: renamed from: a */
        public final Object f66070a;

        /* JADX INFO: renamed from: b */
        public final String f66071b;

        public a(L l, String str) {
            this.f66070a = l;
            this.f66071b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f66070a == aVar.f66070a && this.f66071b.equals(aVar.f66071b);
        }

        public final int hashCode() {
            return this.f66071b.hashCode() + (System.identityHashCode(this.f66070a) * 31);
        }
    }

    /* JADX INFO: renamed from: le.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<L> {
        /* JADX INFO: renamed from: a */
        void mo5451a(L l);
    }

    public C20366h(Looper looper, L l, String str) {
        this.f66067a = new ExecutorC23326a(looper);
        C20856m.m27428i(l, "Listener must not be null");
        this.f66068b = l;
        C20856m.m27424e(str);
        this.f66069c = new a(l, str);
    }
}
