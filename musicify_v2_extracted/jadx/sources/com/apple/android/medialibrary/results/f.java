package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends l {
    public static f o(SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, boolean z10, String str) {
        return new f(l.a.ENTITIES, sVMediaLibraryQueryResultsPtr, z10 ? 0 : 128, str);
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
    @Override // com.apple.android.medialibrary.results.l
    public final synchronized B6.f a(int i10) {
        B6.f fVarA;
        SVEntityNative.SVEntitySRef itemAtIdx;
        fVarA = null;
        fVarA = null;
        fVarA = null;
        fVarA = null;
        fVarA = null;
        fVarA = null;
        ?? r10 = 0;
        try {
            if (!h()) {
                try {
                    itemAtIdx = m().get().getItemAtIdx(i10);
                    if (itemAtIdx != null) {
                        try {
                            if (itemAtIdx.get() != null) {
                                int iType = itemAtIdx.get().type();
                                if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ITEM.a()) {
                                    fVarA = B6.i.a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ALBUM.a()) {
                                    fVarA = B6.b.a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_PLAYLIST.a()) {
                                    fVarA = B6.k.a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ARTIST.a()) {
                                    fVarA = B6.c.a(itemAtIdx, false);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ITEM_ARTIST.a()) {
                                    fVarA = B6.c.a(itemAtIdx, true);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_COMPOSER.a()) {
                                    fVarA = B6.e.a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_GENRE.a()) {
                                    fVarA = B6.g.a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_PERSON.a()) {
                                    fVarA = new B6.j(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_REACTION.a()) {
                                    fVarA = B6.l.a(itemAtIdx);
                                } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_COLLABORATOR.a()) {
                                    fVarA = B6.d.a(itemAtIdx);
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
        return fVarA;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00e3 A[Catch: all -> 0x0011, PHI: r0 r1
      0x00e3: PHI (r0v5 com.apple.android.music.model.CollectionItemView) = (r0v4 com.apple.android.music.model.CollectionItemView), (r0v6 com.apple.android.music.model.CollectionItemView) binds: [B:66:0x00eb, B:62:0x00e1] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r1v4 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef) = 
      (r1v3 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
      (r1v5 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
     binds: [B:66:0x00eb, B:62:0x00e1] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000c, B:63:0x00e3, B:69:0x00f0, B:70:0x00f3, B:13:0x0017, B:15:0x001d, B:17:0x0023, B:19:0x002d, B:21:0x0033, B:23:0x0043, B:58:0x00d8, B:61:0x00de, B:28:0x004f, B:30:0x0057, B:32:0x0065, B:33:0x006b, B:34:0x0071, B:36:0x0079, B:37:0x007e, B:39:0x0086, B:40:0x008b, B:42:0x0093, B:43:0x0098, B:45:0x00a0, B:46:0x00a5, B:48:0x00ad, B:49:0x00b2, B:51:0x00ba, B:52:0x00bf, B:54:0x00c7, B:55:0x00cc, B:57:0x00d4, B:65:0x00e8), top: B:75:0x0001, inners: #2 }] */
    @Override // com.apple.android.medialibrary.results.l, Z6.c, Z6.f
    public final synchronized CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView collectionItemView;
        collectionItemView = null;
        itemAtIdx = null;
        itemAtIdx = null;
        itemAtIdx = null;
        SVEntityNative.SVEntitySRef itemAtIdx = null;
        if (!h()) {
            m mVar = this.f37828d;
            CollectionItemView collectionItemViewB = mVar != null ? mVar.b(i10) : null;
            if (collectionItemViewB == null) {
                try {
                    try {
                        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrM = m();
                        if (sVMediaLibraryQueryResultsPtrM != null && sVMediaLibraryQueryResultsPtrM.get() != null && (itemAtIdx = sVMediaLibraryQueryResultsPtrM.get().getItemAtIdx(i10)) != null && itemAtIdx.get() != null) {
                            int iType = itemAtIdx.get().type();
                            if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ITEM.a()) {
                                collectionItemViewB = C6.a.g(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ALBUM.a()) {
                                collectionItemViewB = itemAtIdx.get().get32BitNumericProperty(BR.isActionDisabled) == 512 ? C6.a.k(itemAtIdx) : C6.a.b(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_PLAYLIST.a()) {
                                collectionItemViewB = C6.a.i(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ARTIST.a()) {
                                collectionItemViewB = C6.a.c(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ITEM_ARTIST.a()) {
                                collectionItemViewB = C6.a.l(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_COMPOSER.a()) {
                                collectionItemViewB = C6.a.e(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_GENRE.a()) {
                                collectionItemViewB = C6.a.f(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_PERSON.a()) {
                                collectionItemViewB = C6.a.h(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_REACTION.a()) {
                                collectionItemViewB = C6.a.j(itemAtIdx);
                            } else if (iType == SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_COLLABORATOR.a()) {
                                collectionItemViewB = C6.a.d(itemAtIdx);
                            }
                            m mVar2 = this.f37828d;
                            if (mVar2 != null && collectionItemViewB != null) {
                                mVar2.a(i10, collectionItemViewB);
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
            collectionItemView = collectionItemViewB;
        }
        return collectionItemView;
    }
}
