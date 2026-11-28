package p420ub;

import com.apple.android.music.storeapi.modelprivate.Request;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.operations.decorators.FpdiRequestDecorator", f = "FpdiRequestDecorator.kt", l = {21}, m = "shouldApplyFPDI")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f76520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Request f76521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f76522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f76523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76524e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, c cVar2) {
        super(cVar2);
        this.f76523d = cVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f76522c = obj;
        this.f76524e |= Integer.MIN_VALUE;
        return this.f76523d.c(null, this);
    }
}
