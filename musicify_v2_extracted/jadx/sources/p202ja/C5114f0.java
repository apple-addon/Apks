package p202ja;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: ja.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LibraryPreferencesManager", f = "LibraryPreferencesManager.kt", l = {587}, m = "getUserSelectedSectionsPosition")
public final class C5114f0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y f60815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60816c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5114f0(Y y10, c cVar) {
        super(cVar);
        this.f60815b = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60814a = obj;
        this.f60816c |= Integer.MIN_VALUE;
        return Y.a(this.f60815b, this);
    }
}
