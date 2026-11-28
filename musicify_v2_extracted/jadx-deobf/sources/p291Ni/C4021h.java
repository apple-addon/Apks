package p291Ni;

import bi.C10055G;
import bi.C10056H;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.playback.util.PlayerConstants;
import dj.C18163b;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p084Di.C0880c;

/* JADX INFO: renamed from: Ni.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4021h {

    /* JADX INFO: renamed from: a */
    public static final Object f13688a;

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f13689b;

    /* JADX INFO: renamed from: c */
    public static final Set<C18164c> f13690c;

    /* JADX INFO: renamed from: d */
    public static final Set<C18167f> f13691d;

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object, java.util.Map] */
    static {
        C18165d c18165d = C0428s.a.f1521j;
        Pair pair = new Pair(c18165d.m24173a(C18167f.m24182o("name")).m24178g(), C0428s.f1468d);
        Pair pair2 = new Pair(c18165d.m24173a(C18167f.m24182o("ordinal")).m24178g(), C18167f.m24182o("ordinal"));
        Pair pair3 = new Pair(C0428s.a.f1484C.m24168a(C18167f.m24182o(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE)), C18167f.m24182o(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE));
        C18164c c18164c = C0428s.a.f1488G;
        Map mapM14324s = C10056H.m14324s(pair, pair2, pair3, new Pair(c18164c.m24168a(C18167f.m24182o(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE)), C18167f.m24182o(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE)), new Pair(C0428s.a.f1516e.m24173a(C18167f.m24182o("length")).m24178g(), C18167f.m24182o("length")), new Pair(c18164c.m24168a(C18167f.m24182o("keys")), C18167f.m24182o("keySet")), new Pair(c18164c.m24168a(C18167f.m24182o("values")), C18167f.m24182o("values")), new Pair(c18164c.m24168a(C18167f.m24182o("entries")), C18167f.m24182o("entrySet")));
        f13688a = mapM14324s;
        Set<Map.Entry> setEntrySet = mapM14324s.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(C10077p.m14397A(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((C18164c) entry.getKey()).f58406a.m24177f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair4 : arrayList) {
            C18167f c18167f = (C18167f) pair4.getSecond();
            Object arrayList2 = linkedHashMap.get(c18167f);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(c18167f, arrayList2);
            }
            ((List) arrayList2).add((C18167f) pair4.getFirst());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C10055G.m14317n(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), C10083v.m14438U((Iterable) entry2.getValue()));
        }
        f13689b = linkedHashMap2;
        ?? r10 = f13688a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r10.entrySet()) {
            String str = C0880c.f2903a;
            C18163b c18163bM1541f = C0880c.m1541f(((C18164c) entry3.getKey()).m24169b().f58406a);
            C19981l.m26522d(c18163bM1541f);
            linkedHashSet.add(c18163bM1541f.m24160a().m24168a((C18167f) entry3.getValue()));
        }
        Set<C18164c> setKeySet = f13688a.keySet();
        f13690c = setKeySet;
        Set<C18164c> set = setKeySet;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C18164c) it.next()).f58406a.m24177f());
        }
        f13691d = C10083v.m14433R0(arrayList3);
    }
}
