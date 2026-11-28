package Jj;

import D7.u;
import java.util.Map;
import p328pi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface a<K, V> extends Map, p328pi.a {

    /* JADX INFO: renamed from: Jj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0080a<K, V> extends Map<K, V>, d {
        a<K, V> build();
    }

    a S(String str, u.a aVar);

    InterfaceC0080a<K, V> r();
}
