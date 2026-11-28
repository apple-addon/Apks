package p028B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.EnumC15503K;
import p006A6.C0076b;

/* JADX INFO: renamed from: B6.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0252i extends C0249f {

    /* JADX INFO: renamed from: a */
    public long f885a;

    /* JADX INFO: renamed from: b */
    public String f886b;

    /* JADX INFO: renamed from: c */
    public a f887c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: B6.i$a */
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

    /* JADX INFO: renamed from: a */
    public static C0252i m516a(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        C0252i c0252i = new C0252i();
        c0252i.f885a = 0L;
        c0252i.f886b = "";
        a aVar = a.MediaTypeSong;
        c0252i.f887c = aVar;
        C0249f.a aVar2 = C0249f.a.NONE;
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVTrack", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(809);
        if (dataProperty != null && dataProperty.get() != null) {
            dataProperty.get().toString();
        }
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(800);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            dataProperty2.get().toString();
        }
        c0252i.f885a = sVEntitySRef.get().persistentID();
        Data.DataPtr dataProperty3 = sVEntitySRef.get().getDataProperty(801);
        if (dataProperty3 != null && dataProperty3.get() != null) {
            dataProperty3.get().toString();
        }
        sVEntitySRef.get().get64BitNumericProperty(0);
        sVEntitySRef.get().get64BitNumericProperty(1);
        sVEntitySRef.get().get64BitNumericProperty(2);
        Data.DataPtr dataProperty4 = sVEntitySRef.get().getDataProperty(802);
        if (dataProperty4 != null && dataProperty4.get() != null) {
            c0252i.f886b = dataProperty4.get().toString();
        }
        sVEntitySRef.get().get64BitNumericProperty(3);
        sVEntitySRef.get().get64BitNumericProperty(4);
        sVEntitySRef.get().get64BitNumericProperty(6);
        sVEntitySRef.get().getBooleanProperty(C13449BR.sidePadding);
        sVEntitySRef.get().get64BitNumericProperty(9);
        sVEntitySRef.get().get32BitNumericProperty(200);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.inviter_email_id);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActionDisabled);
        sVEntitySRef.get().getBooleanProperty(401);
        sVEntitySRef.get().getBooleanProperty(402);
        if (sVEntitySRef.get().getDataProperty(803).get() != null) {
            sVEntitySRef.get().getDataProperty(803).get().toString();
        }
        if (sVEntitySRef.get().getDataProperty(804).get() != null) {
            sVEntitySRef.get().getDataProperty(804).get().toString();
        }
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActionModeActive);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActivated);
        int i10 = sVEntitySRef.get().get32BitNumericProperty(C13449BR.isAvailable);
        if (i10 == 8) {
            c0252i.f887c = aVar;
        } else if (i10 == 1032) {
            c0252i.f887c = a.MediaTypeMusicVideo;
        } else if (i10 == 2048) {
            c0252i.f887c = a.MediaTypeMovie;
        } else if (i10 == 512) {
            c0252i.f887c = a.MediaTypeTVShow;
        }
        sVEntitySRef.get().getBooleanProperty(404);
        sVEntitySRef.get().getBooleanProperty(405);
        sVEntitySRef.get().isShareable();
        sVEntitySRef.get().getStringProperty(601);
        C0249f.a.m513a(sVEntitySRef.get().downloadState());
        if (sVEntitySRef.get().getDataProperty(806).get() != null) {
            sVEntitySRef.get().getDataProperty(806).get().toString();
        }
        sVEntitySRef.get().getBooleanProperty(C13449BR.softKeyboardHeight);
        sVEntitySRef.get().getBooleanProperty(407);
        if (sVEntitySRef.get().getDataProperty(807).get() != null) {
            sVEntitySRef.get().getDataProperty(807).get().toString();
        }
        sVEntitySRef.get().getBooleanProperty(C13449BR.sortOrdering);
        sVEntitySRef.get().getBooleanProperty(C13449BR.sourceData);
        if (sVEntitySRef.get().getDataProperty(810).get() != null) {
            sVEntitySRef.get().getDataProperty(810).get().toString();
        }
        sVEntitySRef.get().get32BitNumericProperty(207);
        sVEntitySRef.get().getDataProperty(805).get().toString();
        sVEntitySRef.get().getStringProperty(EnumC15503K.SMALLEST_WIDTH_TABLET);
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
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isButtonEnabled);
        Data.DataPtr dataProperty10 = sVEntitySRef.get().getDataProperty(812);
        if (dataProperty10 != null && dataProperty10.get() != null) {
            dataProperty10.get().toString();
        }
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isDarkArtwork);
        sVEntitySRef.get().getBooleanProperty(410);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isDigitalMaster);
        return c0252i;
    }
}
