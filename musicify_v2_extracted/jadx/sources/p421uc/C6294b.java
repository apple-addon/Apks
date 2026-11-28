package p421uc;

import android.content.Context;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: uc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidget", f = "RecentlyPlayedWidget.kt", l = {48, 73}, m = "provideGlance")
public final class C6294b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f76586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f76587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6297e f76588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76589d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6294b(C6297e c6297e, c cVar) {
        super(cVar);
        this.f76588c = c6297e;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f76587b = obj;
        this.f76589d |= Integer.MIN_VALUE;
        return this.f76588c.e(null, null, this);
    }
}
