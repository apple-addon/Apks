package tf;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;
import p609e.C18191b;

/* JADX INFO: renamed from: tf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23331d {

    /* JADX INFO: renamed from: a */
    public final a f78002a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23329b f78003b;

    /* JADX INFO: renamed from: c */
    public final View f78004c;

    /* JADX INFO: renamed from: tf.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public OnBackInvokedCallback f78005a;

        /* JADX INFO: renamed from: a */
        public OnBackInvokedCallback mo29634a(final InterfaceC23329b interfaceC23329b) {
            Objects.requireNonNull(interfaceC23329b);
            return new OnBackInvokedCallback() { // from class: tf.c
                public final void onBackInvoked() {
                    interfaceC23329b.mo22250d();
                }
            };
        }

        /* JADX INFO: renamed from: b */
        public void m29635b(InterfaceC23329b interfaceC23329b, View view, boolean z10) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f78005a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackMo29634a = mo29634a(interfaceC23329b);
                this.f78005a = onBackInvokedCallbackMo29634a;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z10 ? 1000000 : 0, onBackInvokedCallbackMo29634a);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m29636c(View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f78005a);
            this.f78005a = null;
        }
    }

    /* JADX INFO: renamed from: tf.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {

        /* JADX INFO: renamed from: tf.d$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC23329b f78006a;

            public a(InterfaceC23329b interfaceC23329b) {
                this.f78006a = interfaceC23329b;
            }

            public final void onBackCancelled() {
                if (b.this.f78005a != null) {
                    this.f78006a.mo22248b();
                }
            }

            public final void onBackInvoked() {
                this.f78006a.mo22250d();
            }

            public final void onBackProgressed(BackEvent backEvent) {
                if (b.this.f78005a != null) {
                    this.f78006a.mo22247a(new C18191b(backEvent));
                }
            }

            public final void onBackStarted(BackEvent backEvent) {
                if (b.this.f78005a != null) {
                    this.f78006a.mo22249c(new C18191b(backEvent));
                }
            }
        }

        @Override // tf.C23331d.a
        /* JADX INFO: renamed from: a */
        public final OnBackInvokedCallback mo29634a(InterfaceC23329b interfaceC23329b) {
            return new a(interfaceC23329b);
        }
    }

    public C23331d(InterfaceC23329b interfaceC23329b, View view) {
        int i10 = Build.VERSION.SDK_INT;
        this.f78002a = i10 >= 34 ? new b() : i10 >= 33 ? new a() : null;
        this.f78003b = interfaceC23329b;
        this.f78004c = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m29633a(boolean z10) {
        a aVar = this.f78002a;
        if (aVar != null) {
            aVar.m29635b(this.f78003b, this.f78004c, z10);
        }
    }
}
