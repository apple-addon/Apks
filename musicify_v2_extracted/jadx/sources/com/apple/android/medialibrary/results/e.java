package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends l {
    public static e o(SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, boolean z10, String str) {
        return new e(l.a.COMPOSERS, sVMediaLibraryQueryResultsPtr, z10 ? 0 : 64, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [org.bytedeco.javacpp.Pointer] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5, types: [org.bytedeco.javacpp.Pointer] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.apple.android.medialibrary.results.l
    public final synchronized B6.f a(int i10) {
        B6.e eVarA;
        SVEntityNative.SVEntitySRef itemAtIdx;
        eVarA = null;
        eVarA = null;
        eVarA = null;
        ?? r10 = 0;
        try {
            if (!h()) {
                try {
                    itemAtIdx = m().get().getItemAtIdx(i10);
                    try {
                        eVarA = B6.e.a(itemAtIdx);
                        i10 = itemAtIdx;
                    } catch (Exception e10) {
                        e = e10;
                        e.getMessage();
                        i10 = itemAtIdx;
                        if (itemAtIdx != null) {
                        }
                        return eVarA;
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
                i10.deallocate();
            }
        } catch (Throwable th3) {
            th = th3;
            r10 = i10;
        }
        return eVarA;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0044 A[Catch: all -> 0x0015, PHI: r0 r1
      0x0044: PHI (r0v5 com.apple.android.music.model.CollectionItemView) = (r0v4 com.apple.android.music.model.CollectionItemView), (r0v6 com.apple.android.music.model.CollectionItemView) binds: [B:29:0x004c, B:25:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r1v4 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef) = 
      (r1v3 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
      (r1v5 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
     binds: [B:29:0x004c, B:25:0x0042] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:26:0x0044, B:32:0x0051, B:33:0x0054, B:13:0x001a, B:15:0x0028, B:17:0x002e, B:19:0x0038, B:28:0x0049), top: B:40:0x0001, inners: #2 }] */
    @Override // com.apple.android.medialibrary.results.l, Z6.c, Z6.f
    public final synchronized CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView collectionItemView;
        collectionItemView = null;
        itemAtIdx = null;
        SVEntityNative.SVEntitySRef itemAtIdx = null;
        if (!h()) {
            CollectionItemView collectionItemViewB = f() ? this.f37828d.b(i10) : null;
            if (collectionItemViewB == null) {
                try {
                    try {
                        itemAtIdx = m().get().getItemAtIdx(i10);
                        if (itemAtIdx != null && itemAtIdx.get() != null) {
                            collectionItemViewB = C6.a.e(itemAtIdx);
                            if (f()) {
                                this.f37828d.a(i10, collectionItemViewB);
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
