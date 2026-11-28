package Ni;

import com.apple.android.music.playback.util.PlayerConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: renamed from: Ni.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1682h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f13514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f13515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<p087dj.c> f13516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<p087dj.f> f13517d;

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object, java.util.Map] */
    static {
        p087dj.d dVar = Bi.s.a.f1532j;
        Pair pair = new Pair(dVar.a(p087dj.f.o("name")).g(), Bi.s.f1480d);
        Pair pair2 = new Pair(dVar.a(p087dj.f.o("ordinal")).g(), p087dj.f.o("ordinal"));
        Pair pair3 = new Pair(Bi.s.a.f1495C.a(p087dj.f.o(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE)), p087dj.f.o(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE));
        p087dj.c cVar = Bi.s.a.f1499G;
        Map mapS = p042bi.H.s(pair, pair2, pair3, new Pair(cVar.a(p087dj.f.o(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE)), p087dj.f.o(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE)), new Pair(Bi.s.a.f1527e.a(p087dj.f.o("length")).g(), p087dj.f.o("length")), new Pair(cVar.a(p087dj.f.o("keys")), p087dj.f.o("keySet")), new Pair(cVar.a(p087dj.f.o("values")), p087dj.f.o("values")), new Pair(cVar.a(p087dj.f.o("entries")), p087dj.f.o("entrySet")));
        f13514a = mapS;
        Set<Map.Entry> setEntrySet = mapS.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(p042bi.p.A(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((p087dj.c) entry.getKey()).f56897a.f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair4 : arrayList) {
            p087dj.f fVar = (p087dj.f) pair4.getSecond();
            Object arrayList2 = linkedHashMap.get(fVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(fVar, arrayList2);
            }
            ((List) arrayList2).add((p087dj.f) pair4.getFirst());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(p042bi.G.n(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), p042bi.v.U((Iterable) entry2.getValue()));
        }
        f13515b = linkedHashMap2;
        ?? r10 = f13514a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r10.entrySet()) {
            String str = Di.c.f2901a;
            p087dj.b bVarF = Di.c.f(((p087dj.c) entry3.getKey()).b().f56897a);
            kotlin.jvm.internal.l.d(bVarF);
            linkedHashSet.add(bVarF.a().a((p087dj.f) entry3.getValue()));
        }
        Set<p087dj.c> setKeySet = f13514a.keySet();
        f13516c = setKeySet;
        Set<p087dj.c> set = setKeySet;
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(((p087dj.c) it.next()).f56897a.f());
        }
        f13517d = p042bi.v.R0(arrayList3);
    }
}
