package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p028B6.C0246c;
import p028B6.C0249f;
import p050C6.C0563a;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10515b extends AbstractC10525l {

    /* JADX INFO: renamed from: f */
    public boolean f38410f;

    /* JADX INFO: renamed from: o */
    public static C10515b m15150o(SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, boolean z10, String str) {
        C10515b c10515b = new C10515b(AbstractC10525l.a.ARTISTS, sVMediaLibraryQueryResultsPtr, z10 ? 0 : 64, str);
        c10515b.f38410f = sVMediaLibraryQueryResultsPtr.get().getBooleanProperty(C13449BR.sidePadding);
        return c10515b;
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
    @Override // com.apple.android.medialibrary.results.AbstractC10525l
    /* JADX INFO: renamed from: a */
    public final synchronized C0249f mo15149a(int i10) {
        C0246c c0246cM510a;
        SVEntityNative.SVEntitySRef itemAtIdx;
        c0246cM510a = null;
        c0246cM510a = null;
        c0246cM510a = null;
        c0246cM510a = null;
        c0246cM510a = null;
        ?? r10 = 0;
        try {
            if (!m15162h()) {
                try {
                    itemAtIdx = m15167m().get().getItemAtIdx(i10);
                    if (itemAtIdx != null) {
                        try {
                            if (itemAtIdx.get() != null) {
                                c0246cM510a = C0246c.m510a(itemAtIdx, this.f38410f);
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
        return c0246cM510a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c A[Catch: all -> 0x0015, PHI: r0 r1
      0x004c: PHI (r0v5 com.apple.android.music.model.CollectionItemView) = (r0v4 com.apple.android.music.model.CollectionItemView), (r0v6 com.apple.android.music.model.CollectionItemView) binds: [B:32:0x0054, B:28:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r1v4 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef) = 
      (r1v3 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
      (r1v5 com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef)
     binds: [B:32:0x0054, B:28:0x004a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:29:0x004c, B:35:0x0059, B:36:0x005c, B:13:0x001a, B:15:0x0028, B:17:0x002e, B:19:0x0032, B:25:0x003f, B:27:0x0045, B:24:0x003b, B:31:0x0051), top: B:41:0x0001, inners: #2 }] */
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
                            collectionItemViewM15170b = this.f38410f ? C0563a.m1114l(itemAtIdx) : C0563a.m1105c(itemAtIdx);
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
}
