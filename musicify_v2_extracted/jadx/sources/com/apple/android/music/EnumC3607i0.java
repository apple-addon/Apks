package com.apple.android.music;

import com.apple.android.music.mediaapi.models.AppleCurator;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Editor;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3607i0 {
    private static final /* synthetic */ EnumC3607i0[] $VALUES;
    public static final EnumC3607i0 CIRCLE;
    public static final EnumC3607i0 SQUARE;

    static {
        EnumC3607i0 enumC3607i0 = new EnumC3607i0("CIRCLE", 0);
        CIRCLE = enumC3607i0;
        EnumC3607i0 enumC3607i1 = new EnumC3607i0("SQUARE", 1);
        SQUARE = enumC3607i1;
        $VALUES = new EnumC3607i0[]{enumC3607i0, enumC3607i1};
    }

    public EnumC3607i0() {
        throw null;
    }

    public static EnumC3607i0 a(MediaEntity mediaEntity) {
        if (mediaEntity instanceof AppleCurator) {
            return ((AppleCurator) mediaEntity).getAppleCuratorKind() == Editor.BrandType.CURATOR ? CIRCLE : SQUARE;
        }
        int contentType = mediaEntity.getContentType();
        return (contentType == 6 || contentType == 11 || contentType == 37 || contentType == 45) ? CIRCLE : SQUARE;
    }

    public static EnumC3607i0 e(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof DelegatingCollectionItemView) {
            collectionItemView = ((DelegatingCollectionItemView) collectionItemView).getItem();
        }
        if (collectionItemView instanceof Editor) {
            return ((Editor) collectionItemView).getBrandType() == Editor.BrandType.CURATOR ? CIRCLE : SQUARE;
        }
        int contentType = collectionItemView.getContentType();
        return (contentType == 6 || contentType == 11 || contentType == 37 || contentType == 45) ? CIRCLE : SQUARE;
    }

    public static EnumC3607i0 valueOf(String str) {
        return (EnumC3607i0) Enum.valueOf(EnumC3607i0.class, str);
    }

    public static EnumC3607i0[] values() {
        return (EnumC3607i0[]) $VALUES.clone();
    }
}
