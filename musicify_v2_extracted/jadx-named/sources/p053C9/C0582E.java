package p053C9;

import ai.C8541r;
import bi.C10056H;
import bi.C10075n;
import bi.C10083v;
import bi.C10087z;
import com.apple.android.music.mediaapi.models.AppleCurator;
import com.apple.android.music.mediaapi.models.Curator;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.Room;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import com.apple.android.music.mediaapi.models.internals.Containers;
import com.apple.android.music.mediaapi.models.internals.Contributors;
import com.apple.android.music.mediaapi.models.internals.HighlightReel;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Results;
import com.apple.android.music.mediaapi.models.internals.Subtitle;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19976g;

/* JADX INFO: renamed from: C9.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0582E {
    /* JADX INFO: renamed from: a */
    public static final MediaApiResponse m1120a(Set set, MediaApiResponse mediaApiResponse) {
        if (mediaApiResponse == null) {
            return null;
        }
        Set set2 = set;
        if (set2 != null && !set2.isEmpty()) {
            mediaApiResponse.setSources(set);
        }
        return mediaApiResponse;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10, types: [T, com.apple.android.music.mediaapi.repository.MediaApiResponse] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0055 -> B:20:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:47:0x00a7
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public static final java.lang.Object m1121b(java.util.List r7, gi.AbstractC18775c r8) {
        /*
            boolean r0 = r8 instanceof p053C9.C0596l
            if (r0 == 0) goto L13
            r0 = r8
            C9.l r0 = (p053C9.C0596l) r0
            int r1 = r0.f2019d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2019d = r1
            goto L18
        L13:
            C9.l r0 = new C9.l
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f2018c
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f2019d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.util.Iterator r7 = r0.f2017b
            kotlin.jvm.internal.F r2 = r0.f2016a
            ai.C8541r.m11034b(r8)
            goto L58
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            kotlin.jvm.internal.F r8 = p195J3.C2535y.m4050a(r8)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            r2 = r8
        L3f:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Laa
            java.lang.Object r8 = r7.next()
            Nj.N r8 = (p292Nj.InterfaceC4066N) r8
            r0.f2016a = r2
            r0.f2017b = r7
            r0.f2019d = r4
            java.lang.Object r8 = r8.mo6171l(r0)
            if (r8 != r1) goto L58
            return r1
        L58:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto L68
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r8.getData()
            if (r5 == 0) goto L68
            int r5 = r5.length
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
        L68:
            if (r8 == 0) goto L3f
            T r5 = r2.f64587a
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            if (r5 == 0) goto L75
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
            goto L76
        L75:
            r5 = r3
        L76:
            if (r5 == 0) goto La7
            int r5 = r5.length
            if (r5 != 0) goto L7c
            goto La7
        L7c:
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r8.getData()
            if (r5 == 0) goto L3f
            int r5 = r5.length
            if (r5 != 0) goto L86
            goto L3f
        L86:
            T r5 = r2.f64587a
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            if (r5 == 0) goto L3f
            if (r5 == 0) goto La2
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r5.getData()
            if (r6 == 0) goto La2
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getData()
            kotlin.jvm.internal.C19981l.m26522d(r8)
            java.lang.Object[] r8 = la.C20236f0.m26715F(r6, r8)
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r8
            goto La3
        La2:
            r8 = r3
        La3:
            r5.setData(r8)
            goto L3f
        La7:
            r2.f64587a = r8
            goto L3f
        Laa:
            T r7 = r2.f64587a
            r8 = r7
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto Lbc
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r8.getData()
            java.util.LinkedHashMap r0 = p053C9.C0584G.m1150h(r0, r3)
            r8.setIdsToIndex(r0)
        Lbc:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1121b(java.util.List, gi.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m1122c(Set<Integer> set) {
        if (set != null && set.size() >= 2) {
            Set<Integer> set2 = set;
            if (((Number) C10083v.m14442X(0, set2)).intValue() == 2 && ((Number) C10083v.m14442X(1, set2)).intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:130:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:133:0x031f  */
    /* JADX WARN: Code duplicated, block: B:136:0x032a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0330  */
    /* JADX WARN: Code duplicated, block: B:141:0x036f  */
    /* JADX WARN: Code duplicated, block: B:144:0x037c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0381  */
    /* JADX WARN: Code duplicated, block: B:147:0x0384  */
    /* JADX WARN: Code duplicated, block: B:149:0x038a  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:154:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:155:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00fc, code lost:
    
        if (r4 == r6) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x011a, code lost:
    
        if (r4 == r6) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0139, code lost:
    
        if (r4 == r6) goto L122;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [T, com.apple.android.music.mediaapi.models.internals.LibraryAttributes] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r13v18, types: [T] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [com.apple.android.music.mediaapi.models.internals.Views] */
    /* JADX WARN: Type inference failed for: r13v7, types: [com.apple.android.music.mediaapi.models.internals.Views] */
    /* JADX WARN: Type inference failed for: r13v9, types: [T] */
    /* JADX WARN: Type inference failed for: r4v25, types: [T] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m1123d(MediaEntity mediaEntity, MediaEntity mediaEntity2, Set set, Set set2, AbstractC18775c abstractC18775c) {
        C0597m c0597m;
        Map<String, Relationship> map;
        Map<String, Relationship> map2;
        C19964F c19964f;
        C19964F c19964f2;
        C19964F c19964f3;
        C19964F c19964f4;
        MediaEntity mediaEntity3;
        C19964F c19964f5;
        C19964F c19964f6;
        C19964F c19964f7;
        MediaEntity mediaEntity4;
        C19964F c19964f8;
        C19964F c19964f9;
        Meta meta;
        String role;
        Meta meta2;
        Meta meta3;
        String role2;
        Meta meta4;
        Meta meta5;
        ?? r10;
        MediaEntity mediaEntity5 = mediaEntity;
        MediaEntity mediaEntity6 = mediaEntity2;
        Set set3 = set;
        Set set4 = set2;
        if (abstractC18775c instanceof C0597m) {
            c0597m = (C0597m) abstractC18775c;
            int i10 = c0597m.f2029k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0597m.f2029k = i10 - Integer.MIN_VALUE;
            } else {
                c0597m = new C0597m(abstractC18775c);
            }
        } else {
            c0597m = new C0597m(abstractC18775c);
        }
        Object objM1139t = c0597m.f2028j;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0597m.f2029k;
        if (i11 == 0) {
            C8541r.m11034b(objM1139t);
            if (mediaEntity6 == null) {
                return mediaEntity5;
            }
            if (mediaEntity5 == null) {
                return mediaEntity6;
            }
            if (set3 == null || !set3.contains(new Integer(2))) {
                Map<String, Relationship> relationships = mediaEntity5.getRelationships();
                Map<String, Relationship> relationships2 = mediaEntity6.getRelationships();
                c0597m.f2020a = mediaEntity5;
                c0597m.f2021b = mediaEntity6;
                c0597m.f2022c = set3;
                c0597m.f2023d = set4;
                c0597m.f2029k = 3;
                objM1139t = m1139t(relationships, relationships2, C10087z.f36821a, null, c0597m);
            } else if (m1122c(set4)) {
                Map<String, Relationship> relationships3 = mediaEntity5.getRelationships();
                Map<String, Relationship> relationships4 = mediaEntity6.getRelationships();
                C0595k c0595k = new C0595k(mediaEntity6, 0);
                c0597m.f2020a = mediaEntity5;
                c0597m.f2021b = mediaEntity6;
                c0597m.f2022c = set3;
                c0597m.f2023d = set4;
                c0597m.f2029k = 1;
                objM1139t = m1139t(relationships3, relationships4, set4, c0595k, c0597m);
            } else {
                Map<String, Relationship> relationships5 = mediaEntity5.getRelationships();
                Map<String, Relationship> relationships6 = mediaEntity6.getRelationships();
                c0597m.f2020a = mediaEntity5;
                c0597m.f2021b = mediaEntity6;
                c0597m.f2022c = set3;
                c0597m.f2023d = set4;
                c0597m.f2029k = 2;
                objM1139t = m1136q(relationships5, relationships6, c0597m);
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            Set set5 = (Set) c0597m.f2023d;
            Set set6 = (Set) c0597m.f2022c;
            MediaEntity mediaEntity7 = c0597m.f2021b;
            MediaEntity mediaEntity8 = c0597m.f2020a;
            C8541r.m11034b(objM1139t);
            set4 = set5;
            mediaEntity5 = mediaEntity8;
            set3 = set6;
            mediaEntity6 = mediaEntity7;
            map = (Map) objM1139t;
        } else if (i11 == 2) {
            Set set7 = (Set) c0597m.f2023d;
            Set set8 = (Set) c0597m.f2022c;
            MediaEntity mediaEntity9 = c0597m.f2021b;
            MediaEntity mediaEntity10 = c0597m.f2020a;
            C8541r.m11034b(objM1139t);
            set4 = set7;
            mediaEntity5 = mediaEntity10;
            set3 = set8;
            mediaEntity6 = mediaEntity9;
            map = (Map) objM1139t;
        } else {
            if (i11 != 3) {
                if (i11 == 4) {
                    c19964f6 = c0597m.f2027h;
                    c19964f9 = c0597m.f2026g;
                    c19964f8 = c0597m.f2025f;
                    c19964f7 = c0597m.f2024e;
                    c19964f5 = (C19964F) c0597m.f2023d;
                    map2 = (Map) c0597m.f2022c;
                    mediaEntity4 = c0597m.f2021b;
                    mediaEntity3 = c0597m.f2020a;
                    C8541r.m11034b(objM1139t);
                    r10 = (Map) objM1139t;
                    MediaEntity mediaEntity11 = mediaEntity4;
                    c19964f4 = c19964f9;
                    mediaEntity6 = mediaEntity11;
                    c19964f3 = c19964f8;
                    c19964f2 = c19964f7;
                    c19964f6.f64587a = r10;
                    mediaEntity5 = mediaEntity3;
                    c19964f = c19964f5;
                    mediaEntity5.setLibraryAttributes((LibraryAttributes) c19964f.f64587a);
                    mediaEntity5.setRelationships(map2);
                    mediaEntity5.setAttributes(mediaEntity5.getAttributes());
                    mediaEntity5.setViews((Map) c19964f4.f64587a);
                    if (c19964f2.f64587a != null) {
                        if (mediaEntity5.getMeta() == null) {
                            mediaEntity5.setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null));
                        }
                        meta5 = mediaEntity5.getMeta();
                        if (meta5 != null) {
                            meta5.setAssociations((Map) c19964f2.f64587a);
                        }
                    }
                    if (c19964f3.f64587a != null) {
                        if (mediaEntity5.getMeta() == null) {
                            mediaEntity5.setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null));
                        }
                        meta4 = mediaEntity5.getMeta();
                        if (meta4 != null) {
                            meta4.setViews((Views) c19964f3.f64587a);
                        }
                    }
                    meta = mediaEntity6.getMeta();
                    if (meta != null) {
                        role = meta.getRole();
                    } else {
                        role = null;
                    }
                    if (role != null) {
                        if (mediaEntity5.getMeta() == null) {
                            mediaEntity5.setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null));
                        }
                        meta2 = mediaEntity5.getMeta();
                        if (meta2 != null) {
                            meta3 = mediaEntity6.getMeta();
                            if (meta3 != null) {
                                role2 = meta3.getRole();
                            } else {
                                role2 = null;
                            }
                            meta2.setRole(role2);
                        }
                    }
                    return mediaEntity5;
                }
                if (i11 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19964f6 = c0597m.f2027h;
                c19964f9 = c0597m.f2026g;
                c19964f8 = c0597m.f2025f;
                c19964f7 = c0597m.f2024e;
                c19964f5 = (C19964F) c0597m.f2023d;
                map2 = (Map) c0597m.f2022c;
                mediaEntity4 = c0597m.f2021b;
                mediaEntity3 = c0597m.f2020a;
                C8541r.m11034b(objM1139t);
                r10 = (Map) objM1139t;
                MediaEntity mediaEntity12 = mediaEntity4;
                c19964f4 = c19964f9;
                mediaEntity6 = mediaEntity12;
                c19964f3 = c19964f8;
                c19964f2 = c19964f7;
                c19964f6.f64587a = r10;
                mediaEntity5 = mediaEntity3;
                c19964f = c19964f5;
                mediaEntity5.setLibraryAttributes((LibraryAttributes) c19964f.f64587a);
                mediaEntity5.setRelationships(map2);
                mediaEntity5.setAttributes(mediaEntity5.getAttributes());
                mediaEntity5.setViews((Map) c19964f4.f64587a);
                if (c19964f2.f64587a != null) {
                    if (mediaEntity5.getMeta() == null) {
                        mediaEntity5.setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null));
                    }
                    meta5 = mediaEntity5.getMeta();
                    if (meta5 != null) {
                        meta5.setAssociations((Map) c19964f2.f64587a);
                    }
                }
                if (c19964f3.f64587a != null) {
                    if (mediaEntity5.getMeta() == null) {
                        mediaEntity5.setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null));
                    }
                    meta4 = mediaEntity5.getMeta();
                    if (meta4 != null) {
                        meta4.setViews((Views) c19964f3.f64587a);
                    }
                }
                meta = mediaEntity6.getMeta();
                if (meta != null) {
                    role = meta.getRole();
                } else {
                    role = null;
                }
                if (role != null) {
                    if (mediaEntity5.getMeta() == null) {
                        mediaEntity5.setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null));
                    }
                    meta2 = mediaEntity5.getMeta();
                    if (meta2 != null) {
                        meta3 = mediaEntity6.getMeta();
                        if (meta3 != null) {
                            role2 = meta3.getRole();
                        } else {
                            role2 = null;
                        }
                        meta2.setRole(role2);
                    }
                }
                return mediaEntity5;
            }
            Set set9 = (Set) c0597m.f2023d;
            Set set10 = (Set) c0597m.f2022c;
            MediaEntity mediaEntity13 = c0597m.f2021b;
            MediaEntity mediaEntity14 = c0597m.f2020a;
            C8541r.m11034b(objM1139t);
            set4 = set9;
            mediaEntity5 = mediaEntity14;
            set3 = set10;
            mediaEntity6 = mediaEntity13;
            map = (Map) objM1139t;
        }
        map2 = map;
        c19964f = new C19964F();
        if (set3 != null && set3.contains(new Integer(1))) {
            c19964f.f64587a = mediaEntity6.getLibraryAttributes();
        }
        c19964f2 = new C19964F();
        if (set3 != null && set3.contains(new Integer(4))) {
            Meta meta6 = mediaEntity5.getMeta();
            ?? associations = meta6 != null ? meta6.getAssociations() : 0;
            Meta meta7 = mediaEntity6.getMeta();
            Map<String, Association> associations2 = meta7 != null ? meta7.getAssociations() : null;
            if (associations == 0) {
                if (associations2 != null) {
                    associations2.size();
                }
                associations = associations2;
            } else if (associations2 != null) {
                associations = C10056H.m14321B(associations);
                for (Map.Entry<String, Association> entry : associations2.entrySet()) {
                    Objects.toString(entry.getKey());
                    associations.put(entry.getKey(), entry.getValue());
                }
                associations.size();
            }
            c19964f2.f64587a = associations;
        }
        c19964f3 = new C19964F();
        if (set3 != null && set3.contains(new Integer(16))) {
            Meta meta8 = mediaEntity5.getMeta();
            ?? views = meta8 != null ? meta8.getViews() : 0;
            Meta meta9 = mediaEntity6.getMeta();
            Views views2 = meta9 != null ? meta9.getViews() : null;
            if (views == 0) {
                views = views2;
            } else if (views2 != null) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                String[] order = views2.getOrder();
                if (order != null) {
                    for (String str : order) {
                        if (!linkedHashSet.contains(str)) {
                            linkedHashSet.add(str);
                        }
                    }
                }
                String[] order2 = views.getOrder();
                if (order2 != null) {
                    for (String str2 : order2) {
                        if (!linkedHashSet.contains(str2)) {
                            linkedHashSet.add(str2);
                        }
                    }
                }
                views = new Views();
                views.setOrder((String[]) linkedHashSet.toArray(new String[0]));
            }
            c19964f3.f64587a = views;
        }
        c19964f4 = new C19964F();
        if (set3 != null && set3.contains(new Integer(8))) {
            m1122c(set4);
            if (m1122c(set4)) {
                Map<String, Relationship> views3 = mediaEntity5.getViews();
                Map<String, Relationship> views4 = mediaEntity6.getViews();
                c0597m.f2020a = mediaEntity5;
                c0597m.f2021b = mediaEntity6;
                c0597m.f2022c = map2;
                c0597m.f2023d = c19964f;
                c0597m.f2024e = c19964f2;
                c0597m.f2025f = c19964f3;
                c0597m.f2026g = c19964f4;
                c0597m.f2027h = c19964f4;
                c0597m.f2029k = 4;
                Object objM1140u = m1140u(views3, views4, set4, c0597m);
                if (objM1140u != enumC18475a) {
                    mediaEntity3 = mediaEntity5;
                    c19964f5 = c19964f;
                    c19964f6 = c19964f4;
                    c19964f7 = c19964f2;
                    mediaEntity4 = mediaEntity6;
                    objM1139t = objM1140u;
                    c19964f8 = c19964f3;
                    c19964f9 = c19964f6;
                    r10 = (Map) objM1139t;
                    MediaEntity mediaEntity15 = mediaEntity4;
                    c19964f4 = c19964f9;
                    mediaEntity6 = mediaEntity15;
                    c19964f3 = c19964f8;
                    c19964f2 = c19964f7;
                    c19964f6.f64587a = r10;
                    mediaEntity5 = mediaEntity3;
                    c19964f = c19964f5;
                }
            } else {
                Map<String, Relationship> views5 = mediaEntity5.getViews();
                Map<String, Relationship> views6 = mediaEntity6.getViews();
                c0597m.f2020a = mediaEntity5;
                c0597m.f2021b = mediaEntity6;
                c0597m.f2022c = map2;
                c0597m.f2023d = c19964f;
                c0597m.f2024e = c19964f2;
                c0597m.f2025f = c19964f3;
                c0597m.f2026g = c19964f4;
                c0597m.f2027h = c19964f4;
                c0597m.f2029k = 5;
                Object objM1136q = m1136q(views5, views6, c0597m);
                if (objM1136q != enumC18475a) {
                    mediaEntity3 = mediaEntity5;
                    c19964f5 = c19964f;
                    c19964f6 = c19964f4;
                    c19964f7 = c19964f2;
                    mediaEntity4 = mediaEntity6;
                    objM1139t = objM1136q;
                    c19964f8 = c19964f3;
                    c19964f9 = c19964f6;
                    r10 = (Map) objM1139t;
                    MediaEntity mediaEntity16 = mediaEntity4;
                    c19964f4 = c19964f9;
                    mediaEntity6 = mediaEntity16;
                    c19964f3 = c19964f8;
                    c19964f2 = c19964f7;
                    c19964f6.f64587a = r10;
                    mediaEntity5 = mediaEntity3;
                    c19964f = c19964f5;
                }
            }
            return enumC18475a;
        }
        mediaEntity5.setLibraryAttributes((LibraryAttributes) c19964f.f64587a);
        mediaEntity5.setRelationships(map2);
        mediaEntity5.setAttributes(mediaEntity5.getAttributes());
        mediaEntity5.setViews((Map) c19964f4.f64587a);
        if (c19964f2.f64587a != null) {
            if (mediaEntity5.getMeta() == null) {
                mediaEntity5.setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null));
            }
            meta5 = mediaEntity5.getMeta();
            if (meta5 != null) {
                meta5.setAssociations((Map) c19964f2.f64587a);
            }
        }
        if (c19964f3.f64587a != null) {
            if (mediaEntity5.getMeta() == null) {
                mediaEntity5.setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null));
            }
            meta4 = mediaEntity5.getMeta();
            if (meta4 != null) {
                meta4.setViews((Views) c19964f3.f64587a);
            }
        }
        meta = mediaEntity6.getMeta();
        if (meta != null) {
            role = meta.getRole();
        } else {
            role = null;
        }
        if (role != null) {
            if (mediaEntity5.getMeta() == null) {
                mediaEntity5.setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null));
            }
            meta2 = mediaEntity5.getMeta();
            if (meta2 != null) {
                meta3 = mediaEntity6.getMeta();
                if (meta3 != null) {
                    role2 = meta3.getRole();
                } else {
                    role2 = null;
                }
                meta2.setRole(role2);
            }
        }
        return mediaEntity5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (m1130k(r5, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0086, code lost:
    
        if (m1127h(r5, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0098, code lost:
    
        if (m1125f(r5, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00aa, code lost:
    
        if (m1126g(r5, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bc, code lost:
    
        if (m1129j(r4, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00e5, code lost:
    
        if (m1132m(r5, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f8, code lost:
    
        if (m1131l(r4, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x011c, code lost:
    
        if (m1133n(r4, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x012f, code lost:
    
        if (m1128i(r4, r0) == r1) goto L98;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1124e(MediaApiResponse mediaApiResponse, AbstractC18775c abstractC18775c) {
        C0598n c0598n;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        MediaEntity mediaEntity2;
        if (abstractC18775c instanceof C0598n) {
            c0598n = (C0598n) abstractC18775c;
            int i10 = c0598n.f2032c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0598n.f2032c = i10 - Integer.MIN_VALUE;
            } else {
                c0598n = new C0598n(abstractC18775c);
            }
        } else {
            c0598n = new C0598n(abstractC18775c);
        }
        Object obj = c0598n.f2031b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        switch (c0598n.f2032c) {
            case 0:
                C8541r.m11034b(obj);
                if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(data)) == null) {
                    return Unit.f64582a;
                }
                if (mediaEntity instanceof Room) {
                    c0598n.f2032c = 1;
                    break;
                } else {
                    if (mediaEntity instanceof Grouping) {
                        c0598n.f2032c = 2;
                    } else if (mediaEntity instanceof AppleCurator) {
                        c0598n.f2032c = 3;
                    } else if (mediaEntity instanceof Curator) {
                        c0598n.f2032c = 4;
                    } else if (mediaEntity instanceof Recommendation) {
                        c0598n.f2032c = 5;
                    } else {
                        if ((mediaEntity instanceof MusicVideo) || (mediaEntity instanceof Song)) {
                            MediaEntity[] data2 = mediaApiResponse.getData();
                            if (data2 != null) {
                                c0598n.f2032c = 6;
                                break;
                            }
                            return Unit.f64582a;
                        }
                        if (!(mediaEntity instanceof MusicSummaries)) {
                            Map<String, Relationship> views = mediaEntity.getViews();
                            c0598n.f2030a = mediaEntity;
                            c0598n.f2032c = 9;
                            if (m1133n(views, c0598n) != enumC18475a) {
                                mediaEntity2 = mediaEntity;
                                Map<String, Relationship> relationships = mediaEntity2.getRelationships();
                                c0598n.f2030a = null;
                                c0598n.f2032c = 10;
                            }
                        } else {
                            Map<String, Relationship> views2 = mediaEntity.getViews();
                            if (views2 == null || views2.isEmpty()) {
                                MediaEntity[] data3 = mediaApiResponse.getData();
                                if (data3 != null) {
                                    c0598n.f2032c = 7;
                                    break;
                                }
                                return Unit.f64582a;
                            }
                            c0598n.f2032c = 8;
                        }
                    }
                    break;
                }
                return enumC18475a;
            case 1:
                C8541r.m11034b(obj);
                return Unit.f64582a;
            case 2:
                C8541r.m11034b(obj);
                return Unit.f64582a;
            case 3:
                C8541r.m11034b(obj);
                return Unit.f64582a;
            case 4:
                C8541r.m11034b(obj);
                return Unit.f64582a;
            case 5:
                C8541r.m11034b(obj);
                return Unit.f64582a;
            case 6:
            case 7:
                C8541r.m11034b(obj);
                return Unit.f64582a;
            case 8:
                C8541r.m11034b(obj);
                return Unit.f64582a;
            case 9:
                mediaEntity2 = c0598n.f2030a;
                C8541r.m11034b(obj);
                Map<String, Relationship> relationships2 = mediaEntity2.getRelationships();
                c0598n.f2030a = null;
                c0598n.f2032c = 10;
                break;
            case 10:
                C8541r.m11034b(obj);
                return Unit.f64582a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m1125f(MediaEntity mediaEntity, AbstractC18775c abstractC18775c) {
        C0599o c0599o;
        Relationship relationship;
        MediaEntity[] entities;
        if (abstractC18775c instanceof C0599o) {
            c0599o = (C0599o) abstractC18775c;
            int i10 = c0599o.f2034b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0599o.f2034b = i10 - Integer.MIN_VALUE;
            } else {
                c0599o = new C0599o(abstractC18775c);
            }
        } else {
            c0599o = new C0599o(abstractC18775c);
        }
        Object obj = c0599o.f2033a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0599o.f2034b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            System.currentTimeMillis();
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            MediaEntity mediaEntity2 = (relationships == null || (relationship = relationships.get(Relationship.GROUPING_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
            if (mediaEntity2 != null) {
                c0599o.f2034b = 1;
                if (m1127h(mediaEntity2, c0599o) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        System.currentTimeMillis();
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public static final Object m1126g(MediaEntity mediaEntity, AbstractC18775c abstractC18775c) {
        C0600p c0600p;
        MediaEntity[] entities;
        if (abstractC18775c instanceof C0600p) {
            c0600p = (C0600p) abstractC18775c;
            int i10 = c0600p.f2036b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0600p.f2036b = i10 - Integer.MIN_VALUE;
            } else {
                c0600p = new C0600p(abstractC18775c);
            }
        } else {
            c0600p = new C0600p(abstractC18775c);
        }
        Object obj = c0600p.f2035a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0600p.f2036b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            System.currentTimeMillis();
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            Relationship relationship = relationships != null ? relationships.get("playlists") : null;
            if (relationship != null && (entities = relationship.getEntities()) != null) {
                c0600p.f2036b = 1;
                if (m1128i(entities, c0600p) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        System.currentTimeMillis();
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0084 -> B:41:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x008e -> B:41:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0094 -> B:41:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a9 -> B:40:0x00aa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h */
    public static final java.lang.Object m1127h(com.apple.android.music.mediaapi.models.MediaEntity r9, gi.AbstractC18775c r10) {
        /*
            boolean r0 = r10 instanceof p053C9.C0601q
            if (r0 == 0) goto L13
            r0 = r10
            C9.q r0 = (p053C9.C0601q) r0
            int r1 = r0.f2043g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2043g = r1
            goto L18
        L13:
            C9.q r0 = new C9.q
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f2042f
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f2043g
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            int r9 = r0.f2041e
            int r2 = r0.f2040d
            int r4 = r0.f2039c
            long r5 = r0.f2037a
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r0.f2038b
            ai.C8541r.m11034b(r10)
            goto Laa
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            ai.C8541r.m11034b(r10)
            long r4 = java.lang.System.currentTimeMillis()
            java.util.Map r9 = r9.getRelationships()
            if (r9 == 0) goto Lad
            java.lang.String r10 = "tabs"
            java.lang.Object r9 = r9.get(r10)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto Lad
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            if (r9 == 0) goto Lad
            java.lang.Object r9 = bi.C10075n.m14359S(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto Lad
            java.util.Map r9 = r9.getRelationships()
            if (r9 == 0) goto Lad
            java.lang.String r10 = "children"
            java.lang.Object r9 = r9.get(r10)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto Lad
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            if (r9 == 0) goto Lad
            int r10 = r9.length
            r2 = 0
            r7 = r9
            r9 = r10
            r10 = r2
            r5 = r4
        L7b:
            if (r2 >= r9) goto Lad
            r4 = r7[r2]
            int r10 = r10 + r3
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto Lab
            java.lang.String r8 = "contents"
            java.lang.Object r4 = r4.get(r8)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto Lab
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto Lab
            r0.f2038b = r7
            r0.f2037a = r5
            r0.f2039c = r10
            r0.f2040d = r2
            r0.f2041e = r9
            r0.f2043g = r3
            java.lang.Object r4 = m1128i(r4, r0)
            if (r4 != r1) goto La9
            return r1
        La9:
            r4 = r10
        Laa:
            r10 = r4
        Lab:
            int r2 = r2 + r3
            goto L7b
        Lad:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r9 = kotlin.Unit.f64582a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1127h(com.apple.android.music.mediaapi.models.MediaEntity, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:59:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0135  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:66:0x0157  */
    /* JADX WARN: Code duplicated, block: B:69:0x0161  */
    /* JADX WARN: Code duplicated, block: B:70:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01db  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x011d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x013e -> B:84:0x01e7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0172 -> B:78:0x01cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0175 -> B:78:0x01cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x01ca -> B:78:0x01cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: i */
    public static final java.lang.Object m1128i(com.apple.android.music.mediaapi.models.MediaEntity[] r35, gi.AbstractC18775c r36) {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1128i(com.apple.android.music.mediaapi.models.MediaEntity[], gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0076  */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x007d -> B:46:0x00d5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a0 -> B:44:0x00cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00b6 -> B:44:0x00cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00cc -> B:44:0x00cf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: j */
    public static final java.lang.Object m1129j(com.apple.android.music.mediaapi.repository.MediaApiResponse r16, gi.AbstractC18775c r17) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1129j(com.apple.android.music.mediaapi.repository.MediaApiResponse, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public static final Object m1130k(MediaEntity mediaEntity, AbstractC18775c abstractC18775c) {
        C0604t c0604t;
        Relationship relationship;
        MediaEntity[] entities;
        if (abstractC18775c instanceof C0604t) {
            c0604t = (C0604t) abstractC18775c;
            int i10 = c0604t.f2061b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0604t.f2061b = i10 - Integer.MIN_VALUE;
            } else {
                c0604t = new C0604t(abstractC18775c);
            }
        } else {
            c0604t = new C0604t(abstractC18775c);
        }
        Object obj = c0604t.f2060a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0604t.f2061b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            System.currentTimeMillis();
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            if (relationships != null && (relationship = relationships.get("contents")) != null && (entities = relationship.getEntities()) != null) {
                c0604t.f2061b = 1;
                if (m1128i(entities, c0604t) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        System.currentTimeMillis();
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public static final Object m1131l(MediaEntity[] mediaEntityArr, AbstractC18775c abstractC18775c) {
        C0605u c0605u;
        MediaEntity mediaEntityUnwrapEntity;
        if (abstractC18775c instanceof C0605u) {
            c0605u = (C0605u) abstractC18775c;
            int i10 = c0605u.f2063b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0605u.f2063b = i10 - Integer.MIN_VALUE;
            } else {
                c0605u = new C0605u(abstractC18775c);
            }
        } else {
            c0605u = new C0605u(abstractC18775c);
        }
        Object obj = c0605u.f2062a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0605u.f2063b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            int length = mediaEntityArr.length;
            System.currentTimeMillis();
            ArrayList arrayList = new ArrayList(mediaEntityArr.length);
            for (MediaEntity mediaEntity : mediaEntityArr) {
                MusicSummaries musicSummaries = mediaEntity instanceof MusicSummaries ? (MusicSummaries) mediaEntity : null;
                if (musicSummaries != null && (mediaEntityUnwrapEntity = musicSummaries.unwrapEntity()) != null) {
                    mediaEntity = mediaEntityUnwrapEntity;
                }
                arrayList.add(mediaEntity);
            }
            MediaEntity[] mediaEntityArr2 = (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
            c0605u.f2063b = 1;
            if (m1128i(mediaEntityArr2, c0605u) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        System.currentTimeMillis();
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x008a -> B:44:0x00a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0090 -> B:44:0x00a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00a5 -> B:43:0x00a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:37:0x008c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: m */
    public static final java.lang.Object m1132m(com.apple.android.music.mediaapi.models.MediaEntity r12, gi.AbstractC18775c r13) {
        /*
            boolean r0 = r13 instanceof p053C9.C0606v
            if (r0 == 0) goto L13
            r0 = r13
            C9.v r0 = (p053C9.C0606v) r0
            int r1 = r0.f2070g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2070g = r1
            goto L18
        L13:
            C9.v r0 = new C9.v
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f2069f
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f2070g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            int r12 = r0.f2068e
            int r2 = r0.f2067d
            long r5 = r0.f2066c
            java.lang.String[] r7 = r0.f2065b
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r0.f2064a
            ai.C8541r.m11034b(r13)
            goto La6
        L33:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3b:
            ai.C8541r.m11034b(r13)
            com.apple.android.music.mediaapi.models.internals.Meta r13 = r12.getMeta()
            if (r13 == 0) goto L4f
            com.apple.android.music.mediaapi.models.internals.Views r13 = r13.getViews()
            if (r13 == 0) goto L4f
            java.lang.String[] r13 = r13.getOrder()
            goto L50
        L4f:
            r13 = r3
        L50:
            if (r13 == 0) goto L58
            int r2 = r13.length
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r2)
        L58:
            long r5 = java.lang.System.currentTimeMillis()
            if (r13 == 0) goto La9
            int r2 = r13.length
            r7 = 0
            r11 = r13
            r13 = r12
            r12 = r2
            r2 = r7
            r7 = r11
        L65:
            if (r2 >= r12) goto La9
            r8 = r7[r2]
            java.util.Map r9 = r13.getViews()
            if (r9 == 0) goto L76
            java.lang.Object r8 = r9.get(r8)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            goto L77
        L76:
            r8 = r3
        L77:
            if (r8 == 0) goto L7c
            r8.getTitle()
        L7c:
            if (r8 == 0) goto L8a
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r8.getEntities()
            if (r9 == 0) goto L8a
            int r9 = r9.length
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
        L8a:
            if (r8 == 0) goto La7
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getEntities()
            if (r8 == 0) goto La7
            r0.f2064a = r13
            r0.f2065b = r7
            r0.f2066c = r5
            r0.f2067d = r2
            r0.f2068e = r12
            r0.f2070g = r4
            java.lang.Object r8 = m1131l(r8, r0)
            if (r8 != r1) goto La5
            return r1
        La5:
            r8 = r13
        La6:
            r13 = r8
        La7:
            int r2 = r2 + r4
            goto L65
        La9:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r12 = kotlin.Unit.f64582a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1132m(com.apple.android.music.mediaapi.models.MediaEntity, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x005d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x009c -> B:39:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:25:0x0063
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: n */
    public static final java.lang.Object m1133n(java.util.Map r9, gi.AbstractC18775c r10) {
        /*
            boolean r0 = r10 instanceof p053C9.C0607w
            if (r0 == 0) goto L13
            r0 = r10
            C9.w r0 = (p053C9.C0607w) r0
            int r1 = r0.f2075e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2075e = r1
            goto L18
        L13:
            C9.w r0 = new C9.w
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f2074d
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f2075e
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            long r4 = r0.f2073c
            java.util.Iterator r9 = r0.f2072b
            java.util.Map r2 = r0.f2071a
            java.util.Map r2 = (java.util.Map) r2
            ai.C8541r.m11034b(r10)
            goto L9d
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            ai.C8541r.m11034b(r10)
            if (r9 == 0) goto L42
            java.util.Set r10 = r9.keySet()
            goto L43
        L42:
            r10 = 0
        L43:
            if (r10 == 0) goto L4e
            int r2 = r10.size()
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r2)
        L4e:
            long r4 = java.lang.System.currentTimeMillis()
            if (r10 == 0) goto L9f
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
            r8 = r10
            r10 = r9
            r9 = r8
        L5d:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L9f
            java.lang.Object r2 = r9.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r10.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L74
            r2.getTitle()
        L74:
            if (r2 == 0) goto L82
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r2.getEntities()
            if (r6 == 0) goto L82
            int r6 = r6.length
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
        L82:
            if (r2 == 0) goto L5d
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L5d
            r6 = r10
            java.util.Map r6 = (java.util.Map) r6
            r0.f2071a = r6
            r0.f2072b = r9
            r0.f2073c = r4
            r0.f2075e = r3
            java.lang.Object r2 = m1128i(r2, r0)
            if (r2 != r1) goto L9c
            return r1
        L9c:
            r2 = r10
        L9d:
            r10 = r2
            goto L5d
        L9f:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r9 = kotlin.Unit.f64582a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1133n(java.util.Map, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x004a -> B:35:0x0085). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0050 -> B:35:0x0085). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0056 -> B:35:0x0085). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0058 -> B:27:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: o */
    public static final java.lang.Object m1134o(com.apple.android.music.mediaapi.models.MediaEntity[] r6, gi.AbstractC18775c r7) {
        /*
            boolean r0 = r7 instanceof p053C9.C0608x
            if (r0 == 0) goto L13
            r0 = r7
            C9.x r0 = (p053C9.C0608x) r0
            int r1 = r0.f2081f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2081f = r1
            goto L18
        L13:
            C9.x r0 = new C9.x
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f2080e
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f2081f
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r6 = r0.f2079d
            int r2 = r0.f2078c
            java.util.Iterator r4 = r0.f2077b
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r0.f2076a
            ai.C8541r.m11034b(r7)
            goto L60
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            ai.C8541r.m11034b(r7)
            int r7 = r6.length
            r2 = 0
        L3c:
            if (r2 >= r7) goto L87
            r4 = r6[r2]
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.CanvasShelvesHeader
            if (r5 != 0) goto L4c
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.CanvasShelvesGroup
            if (r5 != 0) goto L4c
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.CanvasShelvesCollection
            if (r5 == 0) goto L85
        L4c:
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto L85
            java.util.Collection r4 = r4.values()
            if (r4 == 0) goto L85
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            r5 = r6
            r6 = r7
        L60:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L83
            java.lang.Object r7 = r4.next()
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
            if (r7 == 0) goto L60
            r0.f2076a = r5
            r0.f2077b = r4
            r0.f2078c = r2
            r0.f2079d = r6
            r0.f2081f = r3
            java.lang.Object r7 = m1128i(r7, r0)
            if (r7 != r1) goto L60
            return r1
        L83:
            r7 = r6
            r6 = r5
        L85:
            int r2 = r2 + r3
            goto L3c
        L87:
            kotlin.Unit r6 = kotlin.Unit.f64582a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1134o(com.apple.android.music.mediaapi.models.MediaEntity[], gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0121 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0122  */
    /* JADX WARN: Code duplicated, block: B:66:0x012f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0143  */
    /* JADX WARN: Code duplicated, block: B:69:0x0146  */
    /* JADX WARN: Code duplicated, block: B:76:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:82:? A[LOOP:0: B:37:0x0098->B:82:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0082 -> B:37:0x0098). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0122 -> B:64:0x012b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:69:0x0146
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: p */
    public static final java.io.Serializable m1135p(com.apple.android.music.mediaapi.models.internals.Relationship r13, com.apple.android.music.mediaapi.models.internals.Relationship r14, gi.AbstractC18775c r15) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1135p(com.apple.android.music.mediaapi.models.internals.Relationship, com.apple.android.music.mediaapi.models.internals.Relationship, gi.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:36:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00f9 -> B:34:0x00fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01c9 -> B:71:0x01cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: q */
    public static final java.lang.Object m1136q(java.util.Map r16, java.util.Map r17, gi.AbstractC18775c r18) {
        /*
            Method dump skipped, instruction units count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1136q(java.util.Map, java.util.Map, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:130:0x020a  */
    /* JADX WARN: Code duplicated, block: B:131:0x020f  */
    /* JADX WARN: Code duplicated, block: B:137:0x021b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x00ef A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x0105  */
    /* JADX WARN: Code duplicated, block: B:55:0x0108  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX WARN: Code duplicated, block: B:60:0x011a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x012b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0171  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00d9 -> B:50:0x00ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0162 -> B:76:0x016b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:49:0x00d9
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: r */
    public static final java.lang.Object m1137r(com.apple.android.music.mediaapi.repository.MediaApiResponse r11, com.apple.android.music.mediaapi.repository.MediaApiResponse r12, java.util.Set r13, java.util.Set r14, gi.AbstractC18775c r15) {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1137r(com.apple.android.music.mediaapi.repository.MediaApiResponse, com.apple.android.music.mediaapi.repository.MediaApiResponse, java.util.Set, java.util.Set, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:58:0x0107  */
    /* JADX WARN: Code duplicated, block: B:60:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x013a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0147  */
    /* JADX WARN: Code duplicated, block: B:66:0x014d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0150  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0098 -> B:37:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x013a -> B:62:0x0143). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: s */
    public static final java.io.Serializable m1138s(com.apple.android.music.mediaapi.models.internals.Relationship r17, com.apple.android.music.mediaapi.models.internals.Relationship r18, java.util.Set r19, gi.AbstractC18775c r20) {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1138s(com.apple.android.music.mediaapi.models.internals.Relationship, com.apple.android.music.mediaapi.models.internals.Relationship, java.util.Set, gi.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0184 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:46:0x0107  */
    /* JADX WARN: Code duplicated, block: B:48:0x011d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0124  */
    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0166  */
    /* JADX WARN: Code duplicated, block: B:69:0x016d  */
    /* JADX WARN: Code duplicated, block: B:79:0x019c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fe  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0191 -> B:84:0x01fc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x01d9 -> B:83:0x01e6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: t */
    public static final java.lang.Object m1139t(java.util.Map r19, java.util.Map r20, java.util.Set r21, p053C9.C0595k r22, gi.AbstractC18775c r23) {
        /*
            Method dump skipped, instruction units count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1139t(java.util.Map, java.util.Map, java.util.Set, C9.k, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00e3 -> B:34:0x00e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0136 -> B:54:0x0158). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0155 -> B:54:0x0158). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: u */
    public static final java.lang.Object m1140u(java.util.Map r12, java.util.Map r13, java.util.Set r14, gi.AbstractC18775c r15) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p053C9.C0582E.m1140u(java.util.Map, java.util.Map, java.util.Set, gi.c):java.lang.Object");
    }
}
