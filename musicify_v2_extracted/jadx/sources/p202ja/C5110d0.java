package p202ja;

import com.apple.android.music.library.model.LibraryState;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: ja.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LibraryPreferencesManager", f = "LibraryPreferencesManager.kt", l = {672, 684}, m = "getDisplayedLibrarySections")
public final class C5110d0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y f60778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LibraryState f60779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f60780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y f60781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60782e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5110d0(Y y10, c cVar) {
        super(cVar);
        this.f60781d = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60780c = obj;
        this.f60782e |= Integer.MIN_VALUE;
        return this.f60781d.i(null, this);
    }
}
