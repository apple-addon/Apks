package p434Uf;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import p127Fi.C1443i;
import p413Tf.InterfaceC6476r;

/* JADX INFO: renamed from: Uf.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6787a0<V> implements InterfaceC6476r<List<V>>, Serializable {

    /* JADX INFO: renamed from: a */
    public final int f23029a;

    public C6787a0() {
        C1443i.m2484d(2, "expectedValuesPerKey");
        this.f23029a = 2;
    }

    @Override // p413Tf.InterfaceC6476r
    public final Object get() {
        return new ArrayList(this.f23029a);
    }
}
