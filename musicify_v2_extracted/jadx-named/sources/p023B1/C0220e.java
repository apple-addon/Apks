package p023B1;

import android.os.Bundle;
import android.util.Log;
import java.util.Locale;
import java.util.Objects;
import tg.C23341c;
import tg.C23342d;
import tg.InterfaceC23340b;

/* JADX INFO: renamed from: B1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0220e implements InterfaceC0218c {

    /* JADX INFO: renamed from: a */
    public Object f759a;

    /* JADX INFO: renamed from: b */
    public Object f760b;

    public C0220e(CharSequence charSequence, C0219d c0219d) {
        this.f759a = charSequence;
        this.f760b = c0219d;
    }

    @Override // p023B1.InterfaceC0218c
    /* JADX INFO: renamed from: a */
    public int mo424a(int i10) {
        CharSequence charSequence;
        do {
            i10 = ((C0219d) this.f760b).m436h(i10);
            if (i10 != -1) {
                charSequence = (CharSequence) this.f759a;
                if (i10 == charSequence.length()) {
                }
            }
            return -1;
        } while (Character.isWhitespace(charSequence.charAt(i10)));
        return i10;
    }

    @Override // p023B1.InterfaceC0218c
    /* JADX INFO: renamed from: b */
    public int mo425b(int i10) {
        do {
            i10 = ((C0219d) this.f760b).m437i(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f759a).charAt(i10)));
        return i10;
    }

    @Override // p023B1.InterfaceC0218c
    /* JADX INFO: renamed from: c */
    public int mo426c(int i10) {
        do {
            i10 = ((C0219d) this.f760b).m436h(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f759a).charAt(i10 - 1)));
        return i10;
    }

    @Override // p023B1.InterfaceC0218c
    /* JADX INFO: renamed from: d */
    public int mo427d(int i10) {
        do {
            i10 = ((C0219d) this.f760b).m437i(i10);
            if (i10 == -1 || i10 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f759a).charAt(i10 - 1)));
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public void m439e(Bundle bundle) {
        Locale locale = Locale.US;
        Objects.toString(bundle);
        Log.isLoggable("FirebaseCrashlytics", 2);
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            InterfaceC23340b interfaceC23340b = "clx".equals(bundle2.getString("_o")) ? (C23341c) this.f759a : (C23342d) this.f760b;
            if (interfaceC23340b == null) {
                return;
            }
            interfaceC23340b.mo29648b(string, bundle2);
        }
    }
}
