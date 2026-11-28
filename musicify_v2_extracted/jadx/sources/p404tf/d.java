package p404tf;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;
import p089e.C4946b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f76257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p404tf.b f76258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f76259c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public OnBackInvokedCallback f76260a;

        public OnBackInvokedCallback a(final p404tf.b bVar) {
            Objects.requireNonNull(bVar);
            return new OnBackInvokedCallback() { // from class: tf.c
                public final void onBackInvoked() {
                    bVar.d();
                }
            };
        }

        public void b(p404tf.b bVar, View view, boolean z10) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f76260a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackA = a(bVar);
                this.f76260a = onBackInvokedCallbackA;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z10 ? 1000000 : 0, onBackInvokedCallbackA);
            }
        }

        public void c(View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f76260a);
            this.f76260a = null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {

        /* JADX INFO: compiled from: MusicApp */
        public class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p404tf.b f76261a;

            public a(p404tf.b bVar) {
                this.f76261a = bVar;
            }

            public final void onBackCancelled() {
                if (b.this.f76260a != null) {
                    this.f76261a.b();
                }
            }

            public final void onBackInvoked() {
                this.f76261a.d();
            }

            public final void onBackProgressed(BackEvent backEvent) {
                if (b.this.f76260a != null) {
                    this.f76261a.a(new C4946b(backEvent));
                }
            }

            public final void onBackStarted(BackEvent backEvent) {
                if (b.this.f76260a != null) {
                    this.f76261a.c(new C4946b(backEvent));
                }
            }
        }

        @Override // tf.d.a
        public final OnBackInvokedCallback a(p404tf.b bVar) {
            return new a(bVar);
        }
    }

    public d(p404tf.b bVar, View view) {
        int i10 = Build.VERSION.SDK_INT;
        this.f76257a = i10 >= 34 ? new b() : i10 >= 33 ? new a() : null;
        this.f76258b = bVar;
        this.f76259c = view;
    }

    public final void a(boolean z10) {
        a aVar = this.f76257a;
        if (aVar != null) {
            aVar.b(this.f76258b, this.f76259c, z10);
        }
    }
}
