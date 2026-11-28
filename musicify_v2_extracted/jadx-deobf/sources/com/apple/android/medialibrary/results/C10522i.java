package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.music.model.CollectionItemView;
import p028B6.C0249f;
import p028B6.C0252i;
import p050C6.C0563a;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10522i extends AbstractC10525l {
    /* JADX INFO: renamed from: o */
    public static C10522i m15158o(SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, boolean z10, String str) {
        return new C10522i(AbstractC10525l.a.ITEMS, sVMediaLibraryQueryResultsPtr, z10 ? 0 : 1024, str);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[Catch: all -> 0x002c, PHI: r1 r3
      0x0028: PHI (r1v4 B6.i) = (r1v13 B6.i), (r1v7 B6.i) binds: [B:26:0x0035, B:16:0x0026] A[DONT_GENERATE, DONT_INLINE]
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
        C0252i c0252iM516a;
        SVEntityNative.SVEntitySRef itemAtIdx;
        c0252iM516a = null;
        c0252iM516a = null;
        c0252iM516a = null;
        c0252iM516a = null;
        c0252iM516a = null;
        ?? r10 = 0;
        try {
            if (!m15162h()) {
                try {
                    itemAtIdx = m15167m().get().getItemAtIdx(i10);
                    if (itemAtIdx != null) {
                        try {
                            if (itemAtIdx.get() != null) {
                                c0252iM516a = C0252i.m516a(itemAtIdx);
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
        return c0252iM516a;
    }

    @Override // com.apple.android.medialibrary.results.AbstractC10525l, p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final synchronized CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView collectionItemView;
        collectionItemView = null;
        itemAtIdx = null;
        itemAtIdx = null;
        SVEntityNative.SVEntitySRef itemAtIdx = null;
        if (!m15162h()) {
            CollectionItemView collectionItemViewM15170b = m15161f() ? this.f38423d.m15170b(i10) : null;
            try {
                if (collectionItemViewM15170b == null) {
                    try {
                        itemAtIdx = m15167m().get().getItemAtIdx(i10);
                        collectionItemViewM15170b = C0563a.m1109g(itemAtIdx);
                        if (m15161f()) {
                            this.f38423d.m15169a(i10, collectionItemViewM15170b);
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                        if (itemAtIdx != null) {
                        }
                        collectionItemView = collectionItemViewM15170b;
                        return collectionItemView;
                    }
                    itemAtIdx.deallocate();
                }
                collectionItemView = collectionItemViewM15170b;
            } catch (Throwable th2) {
                if (itemAtIdx != null) {
                    itemAtIdx.deallocate();
                }
                throw th2;
            }
        }
        return collectionItemView;
    }
}
