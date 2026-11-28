package p202ja;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.PreferencesManager", f = "PreferencesManager.kt", l = {143}, m = "editPreferences")
public final class D0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E0 f60413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60414c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(E0 e10, c cVar) {
        super(cVar);
        this.f60413b = e10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60412a = obj;
        this.f60414c |= Integer.MIN_VALUE;
        return E0.a(this.f60413b, null, this);
    }
}
