package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p028B6.C0245b;
import p028B6.C0249f;
import p050C6.C0563a;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10514a extends AbstractC10525l {

    /* JADX INFO: renamed from: f */
    public boolean f38409f;

    /* JADX INFO: renamed from: o */
    public static C10514a m15148o(SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, boolean z10, String str) {
        C10514a c10514a = new C10514a(AbstractC10525l.a.ALBUMS, sVMediaLibraryQueryResultsPtr, z10 ? 0 : 128, str);
        c10514a.f38409f = sVMediaLibraryQueryResultsPtr.get().getBooleanProperty(C13449BR.sidePadding);
        return c10514a;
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
    @Override // com.apple.android.medialibrary.results.AbstractC10525l
    /* JADX INFO: renamed from: a */
    public final synchronized C0249f mo15149a(int i10) {
        C0245b c0245bM509a;
        SVEntityNative.SVEntitySRef itemAtIdx;
        c0245bM509a = null;
        c0245bM509a = null;
        c0245bM509a = null;
        ?? r10 = 0;
        try {
            if (!m15162h()) {
                try {
                    itemAtIdx = m15167m().get().getItemAtIdx(i10);
                    try {
                        c0245bM509a = C0245b.m509a(itemAtIdx);
                        i10 = itemAtIdx;
                    } catch (Exception e10) {
                        e = e10;
                        e.getMessage();
                        i10 = itemAtIdx;
                        if (itemAtIdx != null) {
                        }
                        return c0245bM509a;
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
        return c0245bM509a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053 A[Catch: all -> 0x0015, PHI: r0 r1
      0x0053: PHI (r0v5 com.apple.android.music.model.CollectionItemView) = (r0v4 com.apple.android.music.model.CollectionItemView), (r0v7 com.apple.android.music.model.CollectionItemView) binds: [B:31:0x005b, B:27:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r1v4 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef) = 
      (r1v3 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
      (r1v5 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
     binds: [B:31:0x005b, B:27:0x0051] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:28:0x0053, B:34:0x0060, B:35:0x0063, B:13:0x001a, B:15:0x002a, B:18:0x0039, B:24:0x0046, B:26:0x004c, B:23:0x0042, B:30:0x0058), top: B:42:0x0001, inners: #2 }] */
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
                        collectionItemViewM15170b = (this.f38409f || itemAtIdx.get().get32BitNumericProperty(C13449BR.isActionDisabled) == 512) ? C0563a.m1113k(itemAtIdx) : C0563a.m1104b(itemAtIdx);
                        if (m15161f()) {
                            this.f38423d.m15169a(i10, collectionItemViewM15170b);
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
