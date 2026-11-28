package B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f906c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a MediaTypeMovie;
        public static final a MediaTypeMusicVideo;
        public static final a MediaTypeSong;
        public static final a MediaTypeTVShow;

        static {
            a aVar = new a("MediaTypeSong", 0);
            MediaTypeSong = aVar;
            a aVar2 = new a("MediaTypeMusicVideo", 1);
            MediaTypeMusicVideo = aVar2;
            a aVar3 = new a("MediaTypeTVShow", 2);
            MediaTypeTVShow = aVar3;
            a aVar4 = new a("MediaTypeMovie", 3);
            MediaTypeMovie = aVar4;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public static i a(SVEntityNative.SVEntitySRef sVEntitySRef) throws A6.b {
        i iVar = new i();
        iVar.f904a = 0L;
        iVar.f905b = "";
        a aVar = a.MediaTypeSong;
        iVar.f906c = aVar;
        f.a aVar2 = f.a.NONE;
        if (sVEntitySRef.get() == null) {
            throw new A6.b("ERROR Invalid SVTrack", new SVMediaError(SVMediaError.a.InvalidEntity));
        }
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(809);
        if (dataProperty != null && dataProperty.get() != null) {
            dataProperty.get().toString();
        }
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(800);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            dataProperty2.get().toString();
        }
        iVar.f904a = sVEntitySRef.get().persistentID();
        Data.DataPtr dataProperty3 = sVEntitySRef.get().getDataProperty(801);
        if (dataProperty3 != null && dataProperty3.get() != null) {
            dataProperty3.get().toString();
        }
        sVEntitySRef.get().get64BitNumericProperty(0);
        sVEntitySRef.get().get64BitNumericProperty(1);
        sVEntitySRef.get().get64BitNumericProperty(2);
        Data.DataPtr dataProperty4 = sVEntitySRef.get().getDataProperty(802);
        if (dataProperty4 != null && dataProperty4.get() != null) {
            iVar.f905b = dataProperty4.get().toString();
        }
        sVEntitySRef.get().get64BitNumericProperty(3);
        sVEntitySRef.get().get64BitNumericProperty(4);
        sVEntitySRef.get().get64BitNumericProperty(6);
        sVEntitySRef.get().getBooleanProperty(BR.sidePadding);
        sVEntitySRef.get().get64BitNumericProperty(9);
        sVEntitySRef.get().get32BitNumericProperty(200);
        sVEntitySRef.get().get32BitNumericProperty(BR.inviter_email_id);
        sVEntitySRef.get().get32BitNumericProperty(BR.isActionDisabled);
        sVEntitySRef.get().getBooleanProperty(401);
        sVEntitySRef.get().getBooleanProperty(402);
        if (sVEntitySRef.get().getDataProperty(803).get() != null) {
            sVEntitySRef.get().getDataProperty(803).get().toString();
        }
        if (sVEntitySRef.get().getDataProperty(804).get() != null) {
            sVEntitySRef.get().getDataProperty(804).get().toString();
        }
        sVEntitySRef.get().get32BitNumericProperty(BR.isActionModeActive);
        sVEntitySRef.get().get32BitNumericProperty(BR.isActivated);
        int i10 = sVEntitySRef.get().get32BitNumericProperty(BR.isAvailable);
        if (i10 == 8) {
            iVar.f906c = aVar;
        } else if (i10 == 1032) {
            iVar.f906c = a.MediaTypeMusicVideo;
        } else if (i10 == 2048) {
            iVar.f906c = a.MediaTypeMovie;
        } else if (i10 == 512) {
            iVar.f906c = a.MediaTypeTVShow;
        }
        sVEntitySRef.get().getBooleanProperty(404);
        sVEntitySRef.get().getBooleanProperty(405);
        sVEntitySRef.get().isShareable();
        sVEntitySRef.get().getStringProperty(601);
        f.a.a(sVEntitySRef.get().downloadState());
        if (sVEntitySRef.get().getDataProperty(806).get() != null) {
            sVEntitySRef.get().getDataProperty(806).get().toString();
        }
        sVEntitySRef.get().getBooleanProperty(BR.softKeyboardHeight);
        sVEntitySRef.get().getBooleanProperty(407);
        if (sVEntitySRef.get().getDataProperty(807).get() != null) {
            sVEntitySRef.get().getDataProperty(807).get().toString();
        }
        sVEntitySRef.get().getBooleanProperty(BR.sortOrdering);
        sVEntitySRef.get().getBooleanProperty(BR.sourceData);
        if (sVEntitySRef.get().getDataProperty(810).get() != null) {
            sVEntitySRef.get().getDataProperty(810).get().toString();
        }
        sVEntitySRef.get().get32BitNumericProperty(207);
        sVEntitySRef.get().getDataProperty(805).get().toString();
        sVEntitySRef.get().getStringProperty(K.SMALLEST_WIDTH_TABLET);
        sVEntitySRef.get().get64BitNumericProperty(10);
        sVEntitySRef.get().get64BitNumericProperty(11);
        SVEntityNative.SVEntitySRef entity = sVEntitySRef.get().getEntity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        if (entity != null && entity.get() != null && entity.get() != null) {
            Data.DataPtr dataProperty5 = entity.get().getDataProperty(800);
            if (dataProperty5 != null && dataProperty5.get() != null) {
                dataProperty5.get().toString();
            }
            Data.DataPtr dataProperty6 = entity.get().getDataProperty(801);
            if (dataProperty6 != null && dataProperty6.get() != null) {
                dataProperty6.get().toString();
            }
            Data.DataPtr dataProperty7 = entity.get().getDataProperty(802);
            if (dataProperty7 != null && dataProperty7.get() != null) {
                dataProperty7.get().toString();
            }
            Data.DataPtr dataProperty8 = entity.get().getDataProperty(803);
            if (dataProperty8 != null && dataProperty8.get() != null) {
                dataProperty8.get().toString();
            }
            Data.DataPtr dataProperty9 = entity.get().getDataProperty(804);
            if (dataProperty9 != null && dataProperty9.get() != null) {
                dataProperty9.get().toString();
            }
        }
        sVEntitySRef.get().get32BitNumericProperty(BR.isButtonEnabled);
        Data.DataPtr dataProperty10 = sVEntitySRef.get().getDataProperty(812);
        if (dataProperty10 != null && dataProperty10.get() != null) {
            dataProperty10.get().toString();
        }
        sVEntitySRef.get().get32BitNumericProperty(BR.isDarkArtwork);
        sVEntitySRef.get().getBooleanProperty(410);
        sVEntitySRef.get().get32BitNumericProperty(BR.isDigitalMaster);
        return iVar;
    }
}
