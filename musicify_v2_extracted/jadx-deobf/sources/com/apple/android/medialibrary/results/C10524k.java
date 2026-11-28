package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.music.model.CollectionItemView;
import java.util.Vector;
import p028B6.C0249f;
import p028B6.C0254k;
import p050C6.C0563a;
import p280N6.C3923k;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10524k extends AbstractC10525l {
    /* JADX INFO: renamed from: o */
    public static C10524k m15159o(SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, boolean z10, String str) {
        return new C10524k(AbstractC10525l.a.PLAYLISTS, sVMediaLibraryQueryResultsPtr, z10 ? 0 : 64, str);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[Catch: all -> 0x002c, PHI: r1 r3
      0x0028: PHI (r1v4 B6.k) = (r1v13 B6.k), (r1v7 B6.k) binds: [B:26:0x0035, B:16:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r3v4 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef) = 
      (r3v3 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
      (r3v5 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
     binds: [B:26:0x0035, B:16:0x0026] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:17:0x0028, B:29:0x003a, B:30:0x003d), top: B:38:0x0001 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [org.bytedeco.javacpp.Pointer] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    @Override // com.apple.android.medialibrary.results.AbstractC10525l
    /* JADX INFO: renamed from: a */
    public final synchronized C0249f mo15149a(int i10) {
        C0254k c0254kM517a;
        SVEntityNative.SVEntitySRef itemAtIdx;
        c0254kM517a = null;
        c0254kM517a = null;
        c0254kM517a = null;
        c0254kM517a = null;
        c0254kM517a = null;
        ?? r10 = 0;
        try {
            if (!m15162h()) {
                try {
                    itemAtIdx = m15167m().get().getItemAtIdx(i10);
                    if (itemAtIdx != null) {
                        try {
                            if (itemAtIdx.get() != null) {
                                c0254kM517a = C0254k.m517a(itemAtIdx);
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
        return c0254kM517a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0044 A[Catch: all -> 0x0015, PHI: r0 r1
      0x0044: PHI (r0v5 com.apple.android.music.model.CollectionItemView) = (r0v4 com.apple.android.music.model.CollectionItemView), (r0v6 com.apple.android.music.model.CollectionItemView) binds: [B:29:0x004c, B:25:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r1v4 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef) = 
      (r1v3 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
      (r1v5 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
     binds: [B:29:0x004c, B:25:0x0042] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:26:0x0044, B:32:0x0051, B:33:0x0054, B:13:0x001a, B:15:0x0028, B:17:0x002e, B:19:0x0038, B:28:0x0049), top: B:40:0x0001, inners: #2 }] */
    @Override // com.apple.android.medialibrary.results.AbstractC10525l, p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final synchronized CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView collectionItemView;
        collectionItemView = null;
        itemAtIdx = null;
        SVEntityNative.SVEntitySRef itemAtIdx = null;
        if (!m15162h()) {
            CollectionItemView collectionItemViewM15170b = m15161f() ? this.f38423d.m15170b(i10) : null;
            if (collectionItemViewM15170b == null) {
                try {
                    try {
                        itemAtIdx = m15167m().get().getItemAtIdx(i10);
                        if (itemAtIdx != null && itemAtIdx.get() != null) {
                            collectionItemViewM15170b = C0563a.m1111i(itemAtIdx);
                            if (m15161f()) {
                                this.f38423d.m15169a(i10, collectionItemViewM15170b);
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

    @Override // com.apple.android.medialibrary.results.AbstractC10525l
    /* JADX INFO: renamed from: n */
    public final synchronized Vector<C3923k> mo15153n() {
        return super.mo15153n();
    }
}
