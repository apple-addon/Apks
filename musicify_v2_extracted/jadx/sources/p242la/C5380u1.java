package p242la;

import Rb.A;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;
import p042bi.n;

/* JADX INFO: renamed from: la.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5380u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<String> f64187a = n.q0(new String[]{"MORE_TO_HEAR", "RADIO_SHOWS"});

    public static final boolean a(A a10) {
        Map<String, List<String>> map = a10.f16964b;
        l.g(map, "<this>");
        List<String> list = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY);
        return list != null && list.contains("release-year");
    }
}
