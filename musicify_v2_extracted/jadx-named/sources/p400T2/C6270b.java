package p400T2;

import android.text.Editable;
import p359R2.C4953m;

/* JADX INFO: renamed from: T2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6270b extends Editable.Factory {

    /* JADX INFO: renamed from: a */
    public static final Object f21055a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile C6270b f21056b;

    /* JADX INFO: renamed from: c */
    public static Class<?> f21057c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f21057c;
        return cls != null ? new C4953m(cls, charSequence) : super.newEditable(charSequence);
    }
}
