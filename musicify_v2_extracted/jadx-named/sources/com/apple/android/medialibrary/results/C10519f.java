package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p028B6.C0245b;
import p028B6.C0246c;
import p028B6.C0247d;
import p028B6.C0248e;
import p028B6.C0249f;
import p028B6.C0250g;
import p028B6.C0252i;
import p028B6.C0253j;
import p028B6.C0254k;
import p028B6.C0255l;
import p050C6.C0563a;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10519f extends AbstractC10525l {
    /* JADX INFO: renamed from: o */
    public static C10519f m15155o(SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, boolean z10, String str) {
        return new C10519f(AbstractC10525l.a.ENTITIES, sVMediaLibraryQueryResultsPtr, z10 ? 0 : 128, str);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[Catch: all -> 0x00b8, PHI: r1 r4
      0x00b4: PHI (r1v4 B6.f) = (r1v3 B6.f), (r1v17 B6.f) binds: [B:54:0x00c1, B:44:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r4v4 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef) = 
      (r4v3 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
      (r4v5 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
     binds: [B:54:0x00c1, B:44:0x00b2] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:45:0x00b4, B:57:0x00c6, B:58:0x00c9), top: B:64:0x0001 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [org.bytedeco.javacpp.Pointer] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    @Override // com.apple.android.medialibrary.results.AbstractC10525l
    /* JADX INFO: renamed from: a */
    public final synchronized C0249f mo15149a(int i10) {
        C0249f c0249fM511a;
        SVEntityNative.SVEntitySRef itemAtIdx;
        c0249fM511a = null;
        c0249fM511a = null;
        c0249fM511a = null;
        c0249fM511a = null;
        c0249fM511a = null;
        c0249fM511a = null;
        ?? r10 = 0;
        try {
            if (!m15162h()) {
                try {
                    itemAtIdx = m15167m().get().getItemAtIdx(i10);
                    if (itemAtIdx != null) {
                        try {
                            if (itemAtIdx.get() != null) {
                                int iType = itemAtIdx.get().type();
                                if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_ITEM.m15060a()) {
                                    c0249fM511a = C0252i.m516a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_ALBUM.m15060a()) {
                                    c0249fM511a = C0245b.m509a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_PLAYLIST.m15060a()) {
                                    c0249fM511a = C0254k.m517a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_ARTIST.m15060a()) {
                                    c0249fM511a = C0246c.m510a(itemAtIdx, false);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_ITEM_ARTIST.m15060a()) {
                                    c0249fM511a = C0246c.m510a(itemAtIdx, true);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_COMPOSER.m15060a()) {
                                    c0249fM511a = C0248e.m512a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_GENRE.m15060a()) {
                                    c0249fM511a = C0250g.m515a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_PERSON.m15060a()) {
                                    c0249fM511a = new C0253j(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_REACTION.m15060a()) {
                                    c0249fM511a = C0255l.m518a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_COLLABORATOR.m15060a()) {
                                    c0249fM511a = C0247d.m511a(itemAtIdx);
                                }
                            }
                        } catch (Exception e10) {
                            e = e10;
                            e.getMessage();
                            if (itemAtIdx != null) {
                                itemAtIdx.deallocate();
                            }
                        }
                    }
                    if (itemAtIdx != null) {
                        itemAtIdx.deallocate();
                    }
                } catch (Exception e11) {
                    e = e11;
                    itemAtIdx = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r10 != 0) {
                        r10.deallocate();
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            r10 = i10;
        }
        return c0249fM511a;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00e3 A[Catch: all -> 0x0011, PHI: r0 r1
      0x00e3: PHI (r0v5 com.apple.android.music.model.CollectionItemView) = (r0v4 com.apple.android.music.model.CollectionItemView), (r0v6 com.apple.android.music.model.CollectionItemView) binds: [B:66:0x00eb, B:62:0x00e1] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r1v4 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef) = 
      (r1v3 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
      (r1v5 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
     binds: [B:66:0x00eb, B:62:0x00e1] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000c, B:63:0x00e3, B:69:0x00f0, B:70:0x00f3, B:13:0x0017, B:15:0x001d, B:17:0x0023, B:19:0x002d, B:21:0x0033, B:23:0x0043, B:58:0x00d8, B:61:0x00de, B:28:0x004f, B:30:0x0057, B:32:0x0065, B:33:0x006b, B:34:0x0071, B:36:0x0079, B:37:0x007e, B:39:0x0086, B:40:0x008b, B:42:0x0093, B:43:0x0098, B:45:0x00a0, B:46:0x00a5, B:48:0x00ad, B:49:0x00b2, B:51:0x00ba, B:52:0x00bf, B:54:0x00c7, B:55:0x00cc, B:57:0x00d4, B:65:0x00e8), top: B:75:0x0001, inners: #2 }] */
    @Override // com.apple.android.medialibrary.results.AbstractC10525l, p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final synchronized CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView collectionItemView;
        collectionItemView = null;
        itemAtIdx = null;
        itemAtIdx = null;
        itemAtIdx = null;
        SVEntityNative.SVEntitySRef itemAtIdx = null;
        if (!m15162h()) {
            ComponentCallbacksC10526m componentCallbacksC10526m = this.f38423d;
            CollectionItemView collectionItemViewM15170b = componentCallbacksC10526m != null ? componentCallbacksC10526m.m15170b(i10) : null;
            if (collectionItemViewM15170b == null) {
                try {
                    try {
                        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrM15167m = m15167m();
                        if (sVMediaLibraryQueryResultsPtrM15167m != null && sVMediaLibraryQueryResultsPtrM15167m.get() != null && (itemAtIdx = sVMediaLibraryQueryResultsPtrM15167m.get().getItemAtIdx(i10)) != null && itemAtIdx.get() != null) {
                            int iType = itemAtIdx.get().type();
                            if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_ITEM.m15060a()) {
                                collectionItemViewM15170b = C0563a.m1109g(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_ALBUM.m15060a()) {
                                collectionItemViewM15170b = itemAtIdx.get().get32BitNumericProperty(C13449BR.isActionDisabled) == 512 ? C0563a.m1113k(itemAtIdx) : C0563a.m1104b(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_PLAYLIST.m15060a()) {
                                collectionItemViewM15170b = C0563a.m1111i(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_ARTIST.m15060a()) {
                                collectionItemViewM15170b = C0563a.m1105c(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_ITEM_ARTIST.m15060a()) {
                                collectionItemViewM15170b = C0563a.m1114l(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_COMPOSER.m15060a()) {
                                collectionItemViewM15170b = C0563a.m1107e(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_GENRE.m15060a()) {
                                collectionItemViewM15170b = C0563a.m1108f(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_PERSON.m15060a()) {
                                collectionItemViewM15170b = C0563a.m1110h(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_REACTION.m15060a()) {
                                collectionItemViewM15170b = C0563a.m1112j(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.EnumC10495a.ENTITY_TYPE_COLLABORATOR.m15060a()) {
                                collectionItemViewM15170b = C0563a.m1106d(itemAtIdx);
                            }
                            ComponentCallbacksC10526m componentCallbacksC10526m2 = this.f38423d;
                            if (componentCallbacksC10526m2 != null && collectionItemViewM15170b != null) {
                                componentCallbacksC10526m2.m15169a(i10, collectionItemViewM15170b);
                            }
                        }
                        if (itemAtIdx != null) {
                            itemAtIdx.deallocate();
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                        if (itemAtIdx != null) {
                            itemAtIdx.deallocate();
                        }
                    }
                } catch (Throwable th2) {
                    if (itemAtIdx != null) {
                        itemAtIdx.deallocate();
                    }
                    throw th2;
                }
            }
            collectionItemView = collectionItemViewM15170b;
        }
        return collectionItemView;
    }
}
