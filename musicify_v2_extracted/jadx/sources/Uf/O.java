package Uf;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends x0<Object, Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Tf.e f22711b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Iterator it, Tf.e eVar) {
        super(it);
        this.f22711b = eVar;
    }

    @Override // Uf.x0
    public final Object a(Object obj) {
        return this.f22711b.apply(obj);
    }
}
