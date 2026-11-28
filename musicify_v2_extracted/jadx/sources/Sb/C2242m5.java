package Sb;

import java.util.Set;

/* JADX INFO: renamed from: Sb.m5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder", f = "TrackActionButtonStateHolder.kt", l = {558}, m = "queryItemInMediaLibrary")
public final class C2242m5 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f20320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2214i5 f20321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20322c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2242m5(C2214i5 c2214i5, p150gi.c cVar) {
        super(cVar);
        this.f20321b = c2214i5;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f20320a = obj;
        this.f20322c |= Integer.MIN_VALUE;
        Set<p398t8.d> set = C2214i5.f20215o;
        return this.f20321b.i(null, 0L, this);
    }
}
