package p080dc;

import java.util.List;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.util.MediaUtil", f = "MediaUtil.kt", l = {17}, m = "enrichMediaItems")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f56732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f56733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f56734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56735d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, c cVar) {
        super(cVar);
        this.f56734c = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f56733b = obj;
        this.f56735d |= Integer.MIN_VALUE;
        return this.f56734c.a(this, null, null);
    }
}
