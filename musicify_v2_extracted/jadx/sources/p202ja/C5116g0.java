package p202ja;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: ja.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LibraryPreferencesManager", f = "LibraryPreferencesManager.kt", l = {483}, m = "isFilterFavoriteLibrarySection")
public final class C5116g0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y f60820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60821c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5116g0(Y y10, c cVar) {
        super(cVar);
        this.f60820b = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60819a = obj;
        this.f60821c |= Integer.MIN_VALUE;
        return this.f60820b.m(null, this);
    }
}
