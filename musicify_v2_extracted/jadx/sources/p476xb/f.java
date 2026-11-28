package p476xb;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.B;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.protocolactions.engine.ProtocolActionsExecutor", f = "ProtocolActionsExecutor.kt", l = {17}, m = "execute")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f83739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f83740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f83741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public B f83742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f83743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f83744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f83745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f83746h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f83747j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, c cVar) {
        super(cVar);
        this.f83746h = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83745g = obj;
        this.f83747j |= Integer.MIN_VALUE;
        return this.f83746h.a(null, null, this);
    }
}
