package com.apple.android.music;

import com.apple.android.music.mediaapi.models.AppleCurator;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Editor;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12444i0 {
    private static final /* synthetic */ EnumC12444i0[] $VALUES;
    public static final EnumC12444i0 CIRCLE;
    public static final EnumC12444i0 SQUARE;

    static {
        EnumC12444i0 enumC12444i0 = new EnumC12444i0("CIRCLE", 0);
        CIRCLE = enumC12444i0;
        EnumC12444i0 enumC12444i1 = new EnumC12444i0("SQUARE", 1);
        SQUARE = enumC12444i1;
        $VALUES = new EnumC12444i0[]{enumC12444i0, enumC12444i1};
    }

    public EnumC12444i0() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC12444i0 m16367a(MediaEntity mediaEntity) {
        if (mediaEntity instanceof AppleCurator) {
            return ((AppleCurator) mediaEntity).getAppleCuratorKind() == Editor.BrandType.CURATOR ? CIRCLE : SQUARE;
        }
        int contentType = mediaEntity.getContentType();
        return (contentType == 6 || contentType == 11 || contentType == 37 || contentType == 45) ? CIRCLE : SQUARE;
    }

    /* JADX INFO: renamed from: e */
    public static EnumC12444i0 m16368e(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof DelegatingCollectionItemView) {
            collectionItemView = ((DelegatingCollectionItemView) collectionItemView).getItem();
        }
        if (collectionItemView instanceof Editor) {
            return ((Editor) collectionItemView).getBrandType() == Editor.BrandType.CURATOR ? CIRCLE : SQUARE;
        }
        int contentType = collectionItemView.getContentType();
        return (contentType == 6 || contentType == 11 || contentType == 37 || contentType == 45) ? CIRCLE : SQUARE;
    }

    public static EnumC12444i0 valueOf(String str) {
        return (EnumC12444i0) Enum.valueOf(EnumC12444i0.class, str);
    }

    public static EnumC12444i0[] values() {
        return (EnumC12444i0[]) $VALUES.clone();
    }
}
