package p300oa;

import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.model.RadioStation;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static String a(MediaEntity mediaEntity) {
        String subtitle = mediaEntity.getSubtitle();
        if (subtitle == null || subtitle.equals(b(mediaEntity))) {
            return null;
        }
        return subtitle;
    }

    public static String b(MediaEntity mediaEntity) {
        EditorialNotes editorialNotes;
        Attributes attributes = mediaEntity.getAttributes();
        if (attributes != null ? l.c(attributes.getIsLive(), Boolean.TRUE) : false) {
            return mediaEntity.getSubtitle();
        }
        Attributes attributes2 = mediaEntity.getAttributes();
        if (attributes2 == null || (editorialNotes = attributes2.getEditorialNotes()) == null) {
            return null;
        }
        return editorialNotes.getShort();
    }

    public static String c(MediaEntity mediaEntity) {
        EditorialNotes editorialNotes;
        String name;
        Attributes attributes = mediaEntity.getAttributes();
        if (!l.c(attributes != null ? attributes.getStreamingRadioSubType() : null, RadioStation.EPISODE)) {
            return mediaEntity.getTitle();
        }
        Attributes attributes2 = mediaEntity.getAttributes();
        return (attributes2 == null || (editorialNotes = attributes2.getEditorialNotes()) == null || (name = editorialNotes.getName()) == null) ? mediaEntity.getTitle() : name;
    }

    public static boolean d(EditorialElement editorialElement, MediaEntity firstEntity) {
        l.g(firstEntity, "firstEntity");
        if (!l.c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED)) {
            return false;
        }
        Attributes attributes = firstEntity.getAttributes();
        return l.c(attributes != null ? attributes.getStreamingRadioSubType() : null, RadioStation.EPISODE);
    }

    public static boolean e(EditorialElement editorialElement, MediaEntity firstEntity) {
        l.g(firstEntity, "firstEntity");
        if (l.c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED)) {
            Attributes attributes = firstEntity.getAttributes();
            if (attributes != null ? l.c(attributes.getIsLive(), Boolean.TRUE) : false) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(EditorialElement editorialElement, MediaEntity firstEntity) {
        l.g(firstEntity, "firstEntity");
        if (l.c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED) && l.c(firstEntity.getType(), Type.STATIONS.getType())) {
            Attributes attributes = firstEntity.getAttributes();
            if (!(attributes != null ? l.c(attributes.getIsLive(), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }
}
