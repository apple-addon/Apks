package androidx.lifecycle;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f31514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f31515b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f31516c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D f31517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AbstractC2922u.a f31518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f31519c;

        public a(D registry, AbstractC2922u.a event) {
            kotlin.jvm.internal.l.g(registry, "registry");
            kotlin.jvm.internal.l.g(event, "event");
            this.f31517a = registry;
            this.f31518b = event;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f31519c) {
                return;
            }
            this.f31517a.g(this.f31518b);
            this.f31519c = true;
        }
    }

    public Y(F f10) {
        this.f31514a = new D(f10);
    }

    public final void a(AbstractC2922u.a aVar) {
        a aVar2 = this.f31516c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f31514a, aVar);
        this.f31516c = aVar3;
        this.f31515b.postAtFrontOfQueue(aVar3);
    }
}
