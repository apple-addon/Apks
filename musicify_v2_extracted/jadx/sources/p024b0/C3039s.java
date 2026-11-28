package p024b0;

import Ck.C1030o;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;

/* JADX INFO: renamed from: b0.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3039s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1030o f34660a = new C1030o(2);

    /* JADX INFO: renamed from: b0.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2996d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ContentResolver f34661a;

        public a(ContentResolver contentResolver) {
            this.f34661a = contentResolver;
        }

        @Override // p024b0.InterfaceC2996d0
        public final boolean a() {
            try {
                return Settings.System.getInt(this.f34661a, "show_password") > 0;
            } catch (Exception unused) {
                return true;
            }
        }

        @Override // p024b0.InterfaceC2996d0
        public final void b(ContentObserver contentObserver) {
            this.f34661a.unregisterContentObserver(contentObserver);
        }

        @Override // p024b0.InterfaceC2996d0
        public final void c(Uri uri, ContentObserver contentObserver) {
            this.f34661a.registerContentObserver(uri, false, contentObserver);
        }
    }
}
