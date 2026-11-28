package p358r8;

import android.content.Context;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe", f = "FpdiHealthProbe.kt", l = {108, 112}, m = "run")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f74855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f74856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f74857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f74858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f74859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f74860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f74861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f74862h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f74863j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, c cVar) {
        super(cVar);
        this.f74862h = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74861g = obj;
        this.f74863j |= Integer.MIN_VALUE;
        return a.a(this.f74862h, null, null, this);
    }
}
