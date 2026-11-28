package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00192\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/common/MLArtworkObserver;", "Landroidx/lifecycle/K;", "", "", "Landroid/widget/ImageView;", "view", "Lcom/apple/android/music/model/CollectionItemView;", "item", "Lj7/a;", "cropType", "<init>", "(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;)V", "value", "", "onChanged", "([Ljava/lang/String;)V", "Landroid/widget/ImageView;", "getView", "()Landroid/widget/ImageView;", "Lcom/apple/android/music/model/CollectionItemView;", "getItem", "()Lcom/apple/android/music/model/CollectionItemView;", "Lj7/a;", "getCropType", "()Lj7/a;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MLArtworkObserver implements androidx.lifecycle.K<java.lang.String[]> {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.MLArtworkObserver.a Companion = null;
    private static final java.lang.String TAG = "MLArtworkObserver";
    private final p199j7.a cropType;
    private final com.apple.android.music.model.CollectionItemView item;
    private final android.widget.ImageView view;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.common.MLArtworkObserver$a r0 = new com.apple.android.music.common.MLArtworkObserver$a
            r0.<init>()
            com.apple.android.music.common.MLArtworkObserver.Companion = r0
            return
    }

    public MLArtworkObserver(android.widget.ImageView r2, com.apple.android.music.model.CollectionItemView r3, p199j7.a r4) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "cropType"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.view = r2
            r1.item = r3
            r1.cropType = r4
            return
    }

    public final p199j7.a getCropType() {
            r0 = this;
            j7.a r0 = r0.cropType
            return r0
    }

    public final com.apple.android.music.model.CollectionItemView getItem() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            return r0
    }

    public final android.widget.ImageView getView() {
            r0 = this;
            android.widget.ImageView r0 = r0.view
            return r0
    }

    @Override // androidx.lifecycle.K
    public /* bridge */ /* synthetic */ void onChanged(java.lang.String[] r1) {
            r0 = this;
            java.lang.String[] r1 = (java.lang.String[]) r1
            r0.onChanged2(r1)
            return
    }

    /* JADX INFO: renamed from: onChanged, reason: avoid collision after fix types in other method */
    public void onChanged2(java.lang.String[] r18) {
            r17 = this;
            r0 = r17
            com.apple.android.music.model.CollectionItemView r1 = r0.item
            r1.getTitle()
            if (r18 == 0) goto L16
            r4 = 0
            r5 = 0
            java.lang.String r2 = ", "
            r3 = 0
            r6 = 62
            r1 = r18
            p042bi.n.b0(r1, r2, r3, r4, r5, r6)
            goto L18
        L16:
            r1 = r18
        L18:
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L24
            int r5 = r1.length
            if (r5 != r2) goto L24
            r5 = r1[r4]
            r8 = r5
            goto L25
        L24:
            r8 = r3
        L25:
            if (r1 == 0) goto L3a
            int r5 = r1.length
            r6 = r4
            r7 = r6
        L2a:
            if (r6 >= r5) goto L35
            r9 = r1[r6]
            if (r9 == 0) goto L32
            int r7 = r7 + 1
        L32:
            int r6 = r6 + 1
            goto L2a
        L35:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            goto L3b
        L3a:
            r5 = r3
        L3b:
            if (r5 == 0) goto L45
            int r5 = r5.intValue()
            if (r5 <= r2) goto L45
            r12 = r1
            goto L46
        L45:
            r12 = r3
        L46:
            e9.a r6 = new e9.a
            r6.<init>()
            android.widget.ImageView r7 = r0.view
            com.apple.android.music.model.CollectionItemView r9 = r0.item
            j7.a r10 = r0.cropType
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            com.apple.android.music.model.ArtworkVariantType r16 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r11 = 0
            r14 = 0
            r15 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
    }
}
