package T2;

import R2.m;
import android.text.Editable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f20792a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b f20793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class<?> f20794c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f20794c;
        return cls != null ? new m(cls, charSequence) : super.newEditable(charSequence);
    }
}
