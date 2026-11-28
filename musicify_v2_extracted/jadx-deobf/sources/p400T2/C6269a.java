package p400T2;

import android.widget.EditText;

/* JADX INFO: renamed from: T2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6269a {

    /* JADX INFO: renamed from: a */
    public final a f21052a;

    /* JADX INFO: renamed from: T2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends b {

        /* JADX INFO: renamed from: a */
        public final EditText f21053a;

        /* JADX INFO: renamed from: b */
        public final C6275g f21054b;

        public a(EditText editText) {
            this.f21053a = editText;
            C6275g c6275g = new C6275g(editText);
            this.f21054b = c6275g;
            editText.addTextChangedListener(c6275g);
            if (C6270b.f21056b == null) {
                synchronized (C6270b.f21055a) {
                    try {
                        if (C6270b.f21056b == null) {
                            C6270b c6270b = new C6270b();
                            try {
                                C6270b.f21057c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C6270b.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            C6270b.f21056b = c6270b;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            editText.setEditableFactory(C6270b.f21056b);
        }
    }

    /* JADX INFO: renamed from: T2.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
    }

    public C6269a(EditText editText) {
        this.f21052a = new a(editText);
    }
}
