package B1;

import android.os.Bundle;
import android.util.Log;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f783b;

    public e(CharSequence charSequence, d dVar) {
        this.f782a = charSequence;
        this.f783b = dVar;
    }

    @Override // B1.c
    public int a(int i10) {
        CharSequence charSequence;
        do {
            i10 = ((d) this.f783b).h(i10);
            if (i10 != -1) {
                charSequence = (CharSequence) this.f782a;
                if (i10 == charSequence.length()) {
                }
            }
            return -1;
        } while (Character.isWhitespace(charSequence.charAt(i10)));
        return i10;
    }

    @Override // B1.c
    public int b(int i10) {
        do {
            i10 = ((d) this.f783b).i(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f782a).charAt(i10)));
        return i10;
    }

    @Override // B1.c
    public int c(int i10) {
        do {
            i10 = ((d) this.f783b).h(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f782a).charAt(i10 - 1)));
        return i10;
    }

    @Override // B1.c
    public int d(int i10) {
        do {
            i10 = ((d) this.f783b).i(i10);
            if (i10 == -1 || i10 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f782a).charAt(i10 - 1)));
        return i10;
    }

    public void e(Bundle bundle) {
        Locale locale = Locale.US;
        Objects.toString(bundle);
        Log.isLoggable("FirebaseCrashlytics", 2);
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            p405tg.b bVar = "clx".equals(bundle2.getString("_o")) ? (p405tg.c) this.f782a : (p405tg.d) this.f783b;
            if (bVar == null) {
                return;
            }
            bVar.b(string, bundle2);
        }
    }
}
