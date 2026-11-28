package C9;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E {
    public static final MediaApiResponse a(Set set, MediaApiResponse mediaApiResponse) {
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
    public static final java.lang.Object b(java.util.List r7, p150gi.c r8) {
        /*
            boolean r0 = r8 instanceof C9.l
            if (r0 == 0) goto L13
            r0 = r8
            C9.l r0 = (C9.l) r0
            int r1 = r0.f2022d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2022d = r1
            goto L18
        L13:
            C9.l r0 = new C9.l
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f2021c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2022d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.util.Iterator r7 = r0.f2020b
            kotlin.jvm.internal.F r2 = r0.f2019a
            p020ai.r.b(r8)
            goto L58
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            kotlin.jvm.internal.F r8 = J3.C1367y.a(r8)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            r2 = r8
        L3f:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Laa
            java.lang.Object r8 = r7.next()
            Nj.N r8 = (Nj.N) r8
            r0.f2019a = r2
            r0.f2020b = r7
            r0.f2022d = r4
            java.lang.Object r8 = r8.l(r0)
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
            T r5 = r2.f62969a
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
            T r5 = r2.f62969a
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            if (r5 == 0) goto L3f
            if (r5 == 0) goto La2
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r5.getData()
            if (r6 == 0) goto La2
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getData()
            kotlin.jvm.internal.l.d(r8)
            java.lang.Object[] r8 = p242la.C5335f0.F(r6, r8)
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r8
            goto La3
        La2:
            r8 = r3
        La3:
            r5.setData(r8)
            goto L3f
        La7:
            r2.f62969a = r8
            goto L3f
        Laa:
            T r7 = r2.f62969a
            r8 = r7
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto Lbc
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r8.getData()
            java.util.LinkedHashMap r0 = C9.G.h(r0, r3)
            r8.setIdsToIndex(r0)
        Lbc:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.b(java.util.List, gi.c):java.lang.Object");
    }

    public static final boolean c(Set<Integer> set) {
        if (set != null && set.size() >= 2) {
            Set<Integer> set2 = set;
            if (((Number) p042bi.v.X(0, set2)).intValue() == 2 && ((Number) p042bi.v.X(1, set2)).intValue() == 1) {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.Serializable d(com.apple.android.music.mediaapi.models.MediaEntity r41, com.apple.android.music.mediaapi.models.MediaEntity r42, java.util.Set r43, java.util.Set r44, p150gi.c r45) {
        /*
            Method dump skipped, instruction units count: 979
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.d(com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.mediaapi.models.MediaEntity, java.util.Set, java.util.Set, gi.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (k(r5, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0086, code lost:
    
        if (h(r5, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0098, code lost:
    
        if (f(r5, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00aa, code lost:
    
        if (g(r5, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bc, code lost:
    
        if (j(r4, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00e5, code lost:
    
        if (m(r5, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f8, code lost:
    
        if (l(r4, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x011c, code lost:
    
        if (n(r4, r0) == r1) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x012f, code lost:
    
        if (i(r4, r0) == r1) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(com.apple.android.music.mediaapi.repository.MediaApiResponse r4, p150gi.c r5) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.e(com.apple.android.music.mediaapi.repository.MediaApiResponse, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(MediaEntity mediaEntity, p150gi.c cVar) {
        o oVar;
        Relationship relationship;
        MediaEntity[] entities;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f2037b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f2037b = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(cVar);
            }
        } else {
            oVar = new o(cVar);
        }
        Object obj = oVar.f2036a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = oVar.f2037b;
        if (i11 == 0) {
            p020ai.r.b(obj);
            System.currentTimeMillis();
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            MediaEntity mediaEntity2 = (relationships == null || (relationship = relationships.get(Relationship.GROUPING_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
            if (mediaEntity2 != null) {
                oVar.f2037b = 1;
                if (h(mediaEntity2, oVar) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        System.currentTimeMillis();
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(MediaEntity mediaEntity, p150gi.c cVar) {
        p pVar;
        MediaEntity[] entities;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i10 = pVar.f2039b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f2039b = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(cVar);
            }
        } else {
            pVar = new p(cVar);
        }
        Object obj = pVar.f2038a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = pVar.f2039b;
        if (i11 == 0) {
            p020ai.r.b(obj);
            System.currentTimeMillis();
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            Relationship relationship = relationships != null ? relationships.get("playlists") : null;
            if (relationship != null && (entities = relationship.getEntities()) != null) {
                pVar.f2039b = 1;
                if (i(entities, pVar) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        System.currentTimeMillis();
        return Unit.f62964a;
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
    public static final java.lang.Object h(com.apple.android.music.mediaapi.models.MediaEntity r9, p150gi.c r10) {
        /*
            boolean r0 = r10 instanceof C9.q
            if (r0 == 0) goto L13
            r0 = r10
            C9.q r0 = (C9.q) r0
            int r1 = r0.f2046g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2046g = r1
            goto L18
        L13:
            C9.q r0 = new C9.q
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f2045f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2046g
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            int r9 = r0.f2044e
            int r2 = r0.f2043d
            int r4 = r0.f2042c
            long r5 = r0.f2040a
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r0.f2041b
            p020ai.r.b(r10)
            goto Laa
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            p020ai.r.b(r10)
            long r4 = java.lang.System.currentTimeMillis()
            java.util.Map r9 = r9.getRelationships()
            if (r9 == 0) goto Lad
            java.lang.String r10 = "tabs"
            java.lang.Object r9 = r9.get(r10)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto Lad
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            if (r9 == 0) goto Lad
            java.lang.Object r9 = p042bi.n.S(r9)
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
            r0.f2041b = r7
            r0.f2040a = r5
            r0.f2042c = r10
            r0.f2043d = r2
            r0.f2044e = r9
            r0.f2046g = r3
            java.lang.Object r4 = i(r4, r0)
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
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.h(com.apple.android.music.mediaapi.models.MediaEntity, gi.c):java.lang.Object");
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
    public static final java.lang.Object i(com.apple.android.music.mediaapi.models.MediaEntity[] r35, p150gi.c r36) {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.i(com.apple.android.music.mediaapi.models.MediaEntity[], gi.c):java.lang.Object");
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
    public static final java.lang.Object j(com.apple.android.music.mediaapi.repository.MediaApiResponse r16, p150gi.c r17) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.j(com.apple.android.music.mediaapi.repository.MediaApiResponse, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object k(MediaEntity mediaEntity, p150gi.c cVar) {
        t tVar;
        Relationship relationship;
        MediaEntity[] entities;
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i10 = tVar.f2064b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f2064b = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(cVar);
            }
        } else {
            tVar = new t(cVar);
        }
        Object obj = tVar.f2063a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = tVar.f2064b;
        if (i11 == 0) {
            p020ai.r.b(obj);
            System.currentTimeMillis();
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            if (relationships != null && (relationship = relationships.get("contents")) != null && (entities = relationship.getEntities()) != null) {
                tVar.f2064b = 1;
                if (i(entities, tVar) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        System.currentTimeMillis();
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(MediaEntity[] mediaEntityArr, p150gi.c cVar) {
        u uVar;
        MediaEntity mediaEntityUnwrapEntity;
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i10 = uVar.f2066b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                uVar.f2066b = i10 - Integer.MIN_VALUE;
            } else {
                uVar = new u(cVar);
            }
        } else {
            uVar = new u(cVar);
        }
        Object obj = uVar.f2065a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = uVar.f2066b;
        if (i11 == 0) {
            p020ai.r.b(obj);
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
            uVar.f2066b = 1;
            if (i(mediaEntityArr2, uVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        System.currentTimeMillis();
        return Unit.f62964a;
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
    public static final java.lang.Object m(com.apple.android.music.mediaapi.models.MediaEntity r12, p150gi.c r13) {
        /*
            boolean r0 = r13 instanceof C9.v
            if (r0 == 0) goto L13
            r0 = r13
            C9.v r0 = (C9.v) r0
            int r1 = r0.f2073g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2073g = r1
            goto L18
        L13:
            C9.v r0 = new C9.v
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f2072f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2073g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            int r12 = r0.f2071e
            int r2 = r0.f2070d
            long r5 = r0.f2069c
            java.lang.String[] r7 = r0.f2068b
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r0.f2067a
            p020ai.r.b(r13)
            goto La6
        L33:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3b:
            p020ai.r.b(r13)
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
            r0.f2067a = r13
            r0.f2068b = r7
            r0.f2069c = r5
            r0.f2070d = r2
            r0.f2071e = r12
            r0.f2073g = r4
            java.lang.Object r8 = l(r8, r0)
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
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.m(com.apple.android.music.mediaapi.models.MediaEntity, gi.c):java.lang.Object");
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
    public static final java.lang.Object n(java.util.Map r9, p150gi.c r10) {
        /*
            boolean r0 = r10 instanceof C9.w
            if (r0 == 0) goto L13
            r0 = r10
            C9.w r0 = (C9.w) r0
            int r1 = r0.f2078e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2078e = r1
            goto L18
        L13:
            C9.w r0 = new C9.w
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f2077d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2078e
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            long r4 = r0.f2076c
            java.util.Iterator r9 = r0.f2075b
            java.util.Map r2 = r0.f2074a
            java.util.Map r2 = (java.util.Map) r2
            p020ai.r.b(r10)
            goto L9d
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            p020ai.r.b(r10)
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
            r0.f2074a = r6
            r0.f2075b = r9
            r0.f2076c = r4
            r0.f2078e = r3
            java.lang.Object r2 = i(r2, r0)
            if (r2 != r1) goto L9c
            return r1
        L9c:
            r2 = r10
        L9d:
            r10 = r2
            goto L5d
        L9f:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.n(java.util.Map, gi.c):java.lang.Object");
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
    public static final java.lang.Object o(com.apple.android.music.mediaapi.models.MediaEntity[] r6, p150gi.c r7) {
        /*
            boolean r0 = r7 instanceof C9.x
            if (r0 == 0) goto L13
            r0 = r7
            C9.x r0 = (C9.x) r0
            int r1 = r0.f2084f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2084f = r1
            goto L18
        L13:
            C9.x r0 = new C9.x
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f2083e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2084f
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r6 = r0.f2082d
            int r2 = r0.f2081c
            java.util.Iterator r4 = r0.f2080b
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r0.f2079a
            p020ai.r.b(r7)
            goto L60
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p020ai.r.b(r7)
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
            r0.f2079a = r5
            r0.f2080b = r4
            r0.f2081c = r2
            r0.f2082d = r6
            r0.f2084f = r3
            java.lang.Object r7 = i(r7, r0)
            if (r7 != r1) goto L60
            return r1
        L83:
            r7 = r6
            r6 = r5
        L85:
            int r2 = r2 + r3
            goto L3c
        L87:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.o(com.apple.android.music.mediaapi.models.MediaEntity[], gi.c):java.lang.Object");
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
    public static final java.io.Serializable p(com.apple.android.music.mediaapi.models.internals.Relationship r13, com.apple.android.music.mediaapi.models.internals.Relationship r14, p150gi.c r15) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.p(com.apple.android.music.mediaapi.models.internals.Relationship, com.apple.android.music.mediaapi.models.internals.Relationship, gi.c):java.io.Serializable");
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
    public static final java.lang.Object q(java.util.Map r16, java.util.Map r17, p150gi.c r18) {
        /*
            Method dump skipped, instruction units count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.q(java.util.Map, java.util.Map, gi.c):java.lang.Object");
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
    public static final java.lang.Object r(com.apple.android.music.mediaapi.repository.MediaApiResponse r11, com.apple.android.music.mediaapi.repository.MediaApiResponse r12, java.util.Set r13, java.util.Set r14, p150gi.c r15) {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.r(com.apple.android.music.mediaapi.repository.MediaApiResponse, com.apple.android.music.mediaapi.repository.MediaApiResponse, java.util.Set, java.util.Set, gi.c):java.lang.Object");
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
    public static final java.io.Serializable s(com.apple.android.music.mediaapi.models.internals.Relationship r17, com.apple.android.music.mediaapi.models.internals.Relationship r18, java.util.Set r19, p150gi.c r20) {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.s(com.apple.android.music.mediaapi.models.internals.Relationship, com.apple.android.music.mediaapi.models.internals.Relationship, java.util.Set, gi.c):java.io.Serializable");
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
    public static final java.lang.Object t(java.util.Map r19, java.util.Map r20, java.util.Set r21, C9.k r22, p150gi.c r23) {
        /*
            Method dump skipped, instruction units count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.t(java.util.Map, java.util.Map, java.util.Set, C9.k, gi.c):java.lang.Object");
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
    public static final java.lang.Object u(java.util.Map r12, java.util.Map r13, java.util.Set r14, p150gi.c r15) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.E.u(java.util.Map, java.util.Map, java.util.Set, gi.c):java.lang.Object");
    }
}
