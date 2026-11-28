package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37815f;

    public static b o(SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, boolean z10, String str) {
        b bVar = new b(l.a.ARTISTS, sVMediaLibraryQueryResultsPtr, z10 ? 0 : 64, str);
        bVar.f37815f = sVMediaLibraryQueryResultsPtr.get().getBooleanProperty(BR.sidePadding);
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002a A[Catch: all -> 0x002e, PHI: r1 r3
      0x002a: PHI (r1v4 B6.c) = (r1v13 B6.c), (r1v7 B6.c) binds: [B:26:0x0037, B:16:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x002a: PHI (r3v4 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef) = 
      (r3v3 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
      (r3v5 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
     binds: [B:26:0x0037, B:16:0x0028] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:17:0x002a, B:29:0x003c, B:30:0x003f), top: B:38:0x0001 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [org.bytedeco.javacpp.Pointer] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    @Override // com.apple.android.medialibrary.results.l
    public final synchronized B6.f a(int i10) {
        B6.c cVarA;
        SVEntityNative.SVEntitySRef itemAtIdx;
        cVarA = null;
        cVarA = null;
        cVarA = null;
        cVarA = null;
        cVarA = null;
        ?? r10 = 0;
        try {
            if (!h()) {
                try {
                    itemAtIdx = m().get().getItemAtIdx(i10);
                    if (itemAtIdx != null) {
                        try {
                            if (itemAtIdx.get() != null) {
                                cVarA = B6.c.a(itemAtIdx, this.f37815f);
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
        return cVarA;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c A[Catch: all -> 0x0015, PHI: r0 r1
      0x004c: PHI (r0v5 com.apple.android.music.model.CollectionItemView) = (r0v4 com.apple.android.music.model.CollectionItemView), (r0v6 com.apple.android.music.model.CollectionItemView) binds: [B:32:0x0054, B:28:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r1v4 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef) = 
      (r1v3 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
      (r1v5 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
     binds: [B:32:0x0054, B:28:0x004a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:29:0x004c, B:35:0x0059, B:36:0x005c, B:13:0x001a, B:15:0x0028, B:17:0x002e, B:19:0x0032, B:25:0x003f, B:27:0x0045, B:24:0x003b, B:31:0x0051), top: B:41:0x0001, inners: #2 }] */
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
                            collectionItemViewB = this.f37815f ? C6.a.l(itemAtIdx) : C6.a.c(itemAtIdx);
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
