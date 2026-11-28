package T2;

import android.widget.EditText;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0209a f20789a;

    /* JADX INFO: renamed from: T2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0209a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EditText f20790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f20791b;

        public C0209a(EditText editText) {
            this.f20790a = editText;
            g gVar = new g(editText);
            this.f20791b = gVar;
            editText.addTextChangedListener(gVar);
            if (T2.b.f20793b == null) {
                synchronized (T2.b.f20792a) {
                    try {
                        if (T2.b.f20793b == null) {
                            T2.b bVar = new T2.b();
                            try {
                                T2.b.f20794c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, T2.b.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            T2.b.f20793b = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            editText.setEditableFactory(T2.b.f20793b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
    }

    public a(EditText editText) {
        this.f20789a = new C0209a(editText);
    }
}
