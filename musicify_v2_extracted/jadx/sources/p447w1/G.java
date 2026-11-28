package p447w1;

import F7.v;
import java.util.List;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends n implements l<List<Float>, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f80110a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(v vVar) {
        super(1);
        this.f80110a = vVar;
    }

    @Override // p308oi.l
    public final Boolean invoke(List<Float> list) {
        list.add((Float) this.f80110a.invoke());
        return true;
    }
}
