package p795oa;

import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.model.RadioStation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: oa.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21151g {
    /* JADX INFO: renamed from: a */
    public static String m27857a(MediaEntity mediaEntity) {
        String subtitle = mediaEntity.getSubtitle();
        if (subtitle == null || subtitle.equals(m27858b(mediaEntity))) {
            return null;
        }
        return subtitle;
    }

    /* JADX INFO: renamed from: b */
    public static String m27858b(MediaEntity mediaEntity) {
        EditorialNotes editorialNotes;
        Attributes attributes = mediaEntity.getAttributes();
        if (attributes != null ? C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE) : false) {
            return mediaEntity.getSubtitle();
        }
        Attributes attributes2 = mediaEntity.getAttributes();
        if (attributes2 == null || (editorialNotes = attributes2.getEditorialNotes()) == null) {
            return null;
        }
        return editorialNotes.getShort();
    }

    /* JADX INFO: renamed from: c */
    public static String m27859c(MediaEntity mediaEntity) {
        EditorialNotes editorialNotes;
        String name;
        Attributes attributes = mediaEntity.getAttributes();
        if (!C19981l.m26521c(attributes != null ? attributes.getStreamingRadioSubType() : null, RadioStation.EPISODE)) {
            return mediaEntity.getTitle();
        }
        Attributes attributes2 = mediaEntity.getAttributes();
        return (attributes2 == null || (editorialNotes = attributes2.getEditorialNotes()) == null || (name = editorialNotes.getName()) == null) ? mediaEntity.getTitle() : name;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m27860d(EditorialElement editorialElement, MediaEntity firstEntity) {
        C19981l.m26525g(firstEntity, "firstEntity");
        if (!C19981l.m26521c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED)) {
            return false;
        }
        Attributes attributes = firstEntity.getAttributes();
        return C19981l.m26521c(attributes != null ? attributes.getStreamingRadioSubType() : null, RadioStation.EPISODE);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m27861e(EditorialElement editorialElement, MediaEntity firstEntity) {
        C19981l.m26525g(firstEntity, "firstEntity");
        if (C19981l.m26521c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED)) {
            Attributes attributes = firstEntity.getAttributes();
            if (attributes != null ? C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE) : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m27862f(EditorialElement editorialElement, MediaEntity firstEntity) {
        C19981l.m26525g(firstEntity, "firstEntity");
        if (C19981l.m26521c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED) && C19981l.m26521c(firstEntity.getType(), Type.STATIONS.getType())) {
            Attributes attributes = firstEntity.getAttributes();
            if (!(attributes != null ? C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }
}
