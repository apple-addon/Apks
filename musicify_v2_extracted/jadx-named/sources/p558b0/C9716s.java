package p558b0;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import p064Ck.C0706o;

/* JADX INFO: renamed from: b0.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9716s {

    /* JADX INFO: renamed from: a */
    public static final C0706o f35193a = new C0706o(2);

    /* JADX INFO: renamed from: b0.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC9671d0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ContentResolver f35194a;

        public a(ContentResolver contentResolver) {
            this.f35194a = contentResolver;
        }

        @Override // p558b0.InterfaceC9671d0
        /* JADX INFO: renamed from: a */
        public final boolean mo14019a() {
            try {
                return Settings.System.getInt(this.f35194a, "show_password") > 0;
            } catch (Exception unused) {
                return true;
            }
        }

        @Override // p558b0.InterfaceC9671d0
        /* JADX INFO: renamed from: b */
        public final void mo14020b(ContentObserver contentObserver) {
            this.f35194a.unregisterContentObserver(contentObserver);
        }

        @Override // p558b0.InterfaceC9671d0
        /* JADX INFO: renamed from: c */
        public final void mo14021c(Uri uri, ContentObserver contentObserver) {
            this.f35194a.registerContentObserver(uri, false, contentObserver);
        }
    }
}
