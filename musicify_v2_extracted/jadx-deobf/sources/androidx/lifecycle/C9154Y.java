package androidx.lifecycle;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: androidx.lifecycle.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9154Y {

    /* JADX INFO: renamed from: a */
    public final C9134D f31979a;

    /* JADX INFO: renamed from: b */
    public final Handler f31980b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public a f31981c;

    /* JADX INFO: renamed from: androidx.lifecycle.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C9134D f31982a;

        /* JADX INFO: renamed from: b */
        public final AbstractC9187u.a f31983b;

        /* JADX INFO: renamed from: c */
        public boolean f31984c;

        public a(C9134D registry, AbstractC9187u.a event) {
            C19981l.m26525g(registry, "registry");
            C19981l.m26525g(event, "event");
            this.f31982a = registry;
            this.f31983b = event;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f31984c) {
                return;
            }
            this.f31982a.m12775g(this.f31983b);
            this.f31984c = true;
        }
    }

    public C9154Y(ServiceC9136F serviceC9136F) {
        this.f31979a = new C9134D(serviceC9136F);
    }

    /* JADX INFO: renamed from: a */
    public final void m12807a(AbstractC9187u.a aVar) {
        a aVar2 = this.f31981c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f31979a, aVar);
        this.f31981c = aVar3;
        this.f31980b.postAtFrontOfQueue(aVar3);
    }
}
