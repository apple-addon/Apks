package p467W9;

import ai.C8541r;
import bi.C10076o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor;
import com.apple.android.music.mediaapi.models.internals.AssetTokenFlavorKt;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.foothill.sinfs.MiniSinfsController;
import com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: W9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7430b {

    /* JADX INFO: renamed from: a */
    public static final FastPlaybackCache f25161a = FastPlaybackCache.INSTANCE;

    /* JADX INFO: renamed from: b */
    public static C4059J0 f25162b;

    /* JADX INFO: renamed from: W9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.fastplayback.FastPlaybackController$loadMiniSinfsForContainer$1", m24904f = "FastPlaybackController.kt", m24905l = {38, 41}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f25163a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f25164b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f25165c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f25165c = mediaEntity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f25165c, continuation);
            aVar.f25164b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0129 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x012f  */
        /* JADX WARN: Code duplicated, block: B:60:0x0140  */
        /* JADX WARN: Code duplicated, block: B:90:0x0185 A[EDGE_INSN: B:90:0x0185->B:73:0x0185 BREAK  A[LOOP:2: B:56:0x0129->B:96:0x0129], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x0159 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:92:0x015f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:0x0175 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:94:0x016d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:95:0x0165 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x0129 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:98:0x0129 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x0191, code lost:
        
            if (p467W9.C7430b.m9876a(r3, r1, r6, r19) == r2) goto L75;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            Object miniSinfsMetadata;
            HashMap map;
            Iterator it;
            Pair pair;
            String str;
            String str2;
            ArrayList arrayList;
            Map<AssetTokenFlavor, String> extendedAssetUrls;
            Integer endPointType;
            boolean z10 = true;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f25163a;
            MediaEntity mediaEntity = this.f25165c;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4052G = (InterfaceC4052G) this.f25164b;
                    C8541r.m11034b(obj);
                    miniSinfsMetadata = obj;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                mediaEntity.getType();
                mediaEntity.getId();
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4052G = (InterfaceC4052G) this.f25164b;
            mediaEntity.getType();
            mediaEntity.getId();
            MiniSinfsController miniSinfsController = MiniSinfsController.INSTANCE;
            this.f25164b = interfaceC4052G;
            this.f25163a = 1;
            miniSinfsMetadata = miniSinfsController.getMiniSinfsMetadata(this);
            if (miniSinfsMetadata != enumC18475a) {
            }
            return enumC18475a;
            MiniSinfsMetadata miniSinfsMetadata2 = (MiniSinfsMetadata) miniSinfsMetadata;
            FastPlaybackCache fastPlaybackCache = C7430b.f25161a;
            fastPlaybackCache.checkVersion(miniSinfsMetadata2.getVersion());
            Attributes attributes = mediaEntity.getAttributes();
            Objects.toString(attributes != null ? attributes.getExtendedAssetUrls() : null);
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            Relationship relationship = relationships != null ? relationships.get("tracks") : null;
            MediaEntity[] entities = relationship != null ? relationship.getEntities() : null;
            ArrayList arrayList2 = new ArrayList();
            if (entities == null) {
                map = new HashMap();
                it = arrayList2.iterator();
                C19981l.m26524f(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    C19981l.m26524f(next, "next(...)");
                    pair = (Pair) next;
                    if (C4054H.m6148g(interfaceC4052G)) {
                        break;
                        break;
                    }
                    str = (String) pair.getFirst();
                    str2 = (String) pair.getSecond();
                    if (MediaAssetCacheManager.INSTANCE.getAssetInfo(Long.parseLong(str), 3, str2) != null) {
                        if (fastPlaybackCache.isAvailable(str, str2)) {
                            if (map.containsKey(str)) {
                                arrayList = (ArrayList) map.get(str);
                                if (arrayList != null) {
                                    arrayList.add(AssetTokenFlavorKt.nameStringToFlavor(str2));
                                }
                            } else {
                                map.put(str, C10076o.m14386p(AssetTokenFlavorKt.nameStringToFlavor(str2)));
                            }
                        }
                    }
                }
            } else {
                int length = entities.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        map = new HashMap();
                        it = arrayList2.iterator();
                        C19981l.m26524f(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next2 = it.next();
                            C19981l.m26524f(next2, "next(...)");
                            pair = (Pair) next2;
                            if (C4054H.m6148g(interfaceC4052G)) {
                                break;
                            }
                            str = (String) pair.getFirst();
                            str2 = (String) pair.getSecond();
                            try {
                                if (MediaAssetCacheManager.INSTANCE.getAssetInfo(Long.parseLong(str), 3, str2) != null) {
                                    if (fastPlaybackCache.isAvailable(str, str2)) {
                                        if (map.containsKey(str)) {
                                            arrayList = (ArrayList) map.get(str);
                                            if (arrayList != null) {
                                                arrayList.add(AssetTokenFlavorKt.nameStringToFlavor(str2));
                                            }
                                        } else {
                                            map.put(str, C10076o.m14386p(AssetTokenFlavorKt.nameStringToFlavor(str2)));
                                        }
                                    }
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                    } else {
                        MediaEntity mediaEntity2 = entities[i11];
                        if (C4054H.m6148g(interfaceC4052G)) {
                            boolean z11 = z10;
                            String id2 = mediaEntity2.getId();
                            Attributes attributes2 = mediaEntity2.getAttributes();
                            LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
                            boolean isDownloaded = libraryAttributes != null ? libraryAttributes.getIsDownloaded() : false;
                            ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                            int iIntValue = (itemLibraryAttributes == null || (endPointType = itemLibraryAttributes.getEndPointType()) == null) ? 3 : endPointType.intValue();
                            if (id2 != null && !isDownloaded && iIntValue == 3 && attributes2 != null && (extendedAssetUrls = attributes2.getExtendedAssetUrls()) != null) {
                                for (Map.Entry<AssetTokenFlavor, String> entry : extendedAssetUrls.entrySet()) {
                                    AssetTokenFlavor key = entry.getKey();
                                    String value = entry.getValue();
                                    Objects.toString(key);
                                    Objects.toString(value);
                                    fastPlaybackCache.addAssetUrl(id2, AssetTokenFlavorKt.flavorToNameString(entry.getKey()), entry.getValue());
                                    arrayList2.add(new Pair(id2, AssetTokenFlavorKt.flavorToNameString(entry.getKey())));
                                }
                            }
                            i11++;
                            z10 = z11;
                        } else {
                            map = new HashMap();
                        }
                    }
                }
            }
            FastPlaybackCache fastPlaybackCache2 = C7430b.f25161a;
            this.f25164b = null;
            this.f25163a = 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ca A[Catch: Exception -> 0x0197, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e2 A[Catch: Exception -> 0x0197, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0104 A[Catch: Exception -> 0x0197, LOOP:3: B:45:0x00fe->B:47:0x0104, LOOP_END, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x012a A[Catch: Exception -> 0x0197, LOOP:4: B:49:0x0124->B:51:0x012a, LOOP_END, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x014f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0150  */
    /* JADX WARN: Code duplicated, block: B:59:0x0161 A[Catch: Exception -> 0x0197, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x017c A[Catch: Exception -> 0x0197, LOOP:1: B:63:0x0176->B:65:0x017c, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0150 -> B:56:0x0152). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m9876a(p292Nj.InterfaceC4052G r12, java.util.HashMap r13, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r14, gi.AbstractC18775c r15) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p467W9.C7430b.m9876a(Nj.G, java.util.HashMap, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata, gi.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public static void m9877b(InterfaceC4052G interfaceC4052G, MediaEntity mediaEntity) {
        C4059J0 c4059j0 = f25162b;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        C7858c c7858c = C4087Y.f13770a;
        f25162b = C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new a(mediaEntity, null), 2);
    }
}
