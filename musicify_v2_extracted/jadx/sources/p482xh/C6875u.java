package p482xh;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: renamed from: xh.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6875u extends n implements l<Z<Object>, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W<Object> f84096a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6875u(W<Object> w) {
        super(1);
        this.f84096a = w;
    }

    @Override // p308oi.l
    public final Unit invoke(Z<Object> z10) {
        Z<Object> DraggableAnchors = z10;
        kotlin.jvm.internal.l.g(DraggableAnchors, "$this$DraggableAnchors");
        for (Map.Entry entry : this.f84096a.f83989d.entrySet()) {
            DraggableAnchors.f83993a.put(entry.getKey(), Float.valueOf(((Number) entry.getValue()).floatValue()));
        }
        return Unit.f62964a;
    }
}
