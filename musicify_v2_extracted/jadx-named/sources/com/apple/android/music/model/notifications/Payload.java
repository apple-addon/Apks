package com.apple.android.music.model.notifications;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import dk.InterfaceC18177e;
import fk.C18516E;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p234L0.C3408a;
import p274N0.C3793i;
import p274N0.C3796l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18817l;
import p660gk.C18819n;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b$\b\u0017\u0018\u0000 A2\u00020\u0001:\u0004BCDAB\u0099\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017B\u0097\u0001\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0016\u0010\u001bJ'\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b/\u0010.R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b0\u0010.R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u00101\u0012\u0004\b4\u00105\u001a\u0004\b2\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u00107\u001a\u0004\b8\u00109R%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b=\u0010.R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010>\u001a\u0004\b?\u0010@¨\u0006E"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Payload;", "", "", "version", "Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "category", "", "title", MimeTypes.BASE_TYPE_TEXT, "artworkUrl", "Lgk/l;", "notificationMetrics", "", "isExplicit", "", "Lcom/apple/android/music/model/notifications/Button;", "buttons", "Ljava/util/HashMap;", "additionalProperties", InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT, "Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "payloadType", "<init>", "(ILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/model/notifications/Payload;Lek/b;Ldk/e;)V", "getCategory", "()Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "getIsExplicit", "()Z", "I", "getVersion", "()I", "Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getText", "getArtworkUrl", "Lgk/l;", "getNotificationMetrics", "()Lgk/l;", "getNotificationMetrics$annotations", "()V", "Z", "Ljava/util/List;", "getButtons", "()Ljava/util/List;", "Ljava/util/HashMap;", "getAdditionalProperties", "()Ljava/util/HashMap;", "getNotAfter", "Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "getPayloadType", "()Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "Companion", "NotificationType", "PayloadType", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class Payload {
    private static final InterfaceC10091c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final HashMap<String, String> additionalProperties;
    private final String artworkUrl;
    private final List<Button> buttons;
    private final NotificationType category;
    private final boolean isExplicit;
    private final String notAfter;
    private final AbstractC18817l notificationMetrics;
    private final PayloadType payloadType;
    private final String text;
    private final String title;
    private final int version;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Payload$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Payload;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Payload> serializer() {
            return Payload$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "", "<init>", "(Ljava/lang/String;I)V", PushNotificationsService.NOTIFICATIONS_CHANNEL_SOCIAL, "CONTENT", "OTHER", "Companion", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC10096h
    public enum NotificationType {
        SOCIAL,
        CONTENT,
        OTHER;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final InterfaceC8534k<InterfaceC10091c<Object>> $cachedSerializer$delegate = C8535l.m11030a(EnumC8536m.PUBLICATION, new C3793i(2));

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Payload$NotificationType$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            private Companion() {
            }

            private final /* synthetic */ InterfaceC10091c get$cachedSerializer() {
                return (InterfaceC10091c) NotificationType.$cachedSerializer$delegate.getValue();
            }

            public final InterfaceC10091c<NotificationType> serializer() {
                return get$cachedSerializer();
            }

            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ InterfaceC10091c _init_$_anonymous_() {
            return C3408a.m5305j("com.apple.android.music.model.notifications.Payload.NotificationType", values(), new String[]{"social", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, null}, new Annotation[][]{null, null, null});
        }

        public static InterfaceC18961a<NotificationType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "", "<init>", "(Ljava/lang/String;I)V", "ProfileStatusChange", "Companion", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC10096h
    public enum PayloadType {
        ProfileStatusChange;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final InterfaceC8534k<InterfaceC10091c<Object>> $cachedSerializer$delegate = C8535l.m11030a(EnumC8536m.PUBLICATION, new C3796l(2));

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Payload$PayloadType$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            private Companion() {
            }

            private final /* synthetic */ InterfaceC10091c get$cachedSerializer() {
                return (InterfaceC10091c) PayloadType.$cachedSerializer$delegate.getValue();
            }

            public final InterfaceC10091c<PayloadType> serializer() {
                return get$cachedSerializer();
            }

            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ InterfaceC10091c _init_$_anonymous_() {
            return C3408a.m5305j("com.apple.android.music.model.notifications.Payload.PayloadType", values(), new String[]{"mercury:social:profile-status-change"}, new Annotation[][]{null});
        }

        public static InterfaceC18961a<PayloadType> getEntries() {
            return $ENTRIES;
        }
    }

    static {
        InterfaceC10091c<NotificationType> interfaceC10091cSerializer = NotificationType.INSTANCE.serializer();
        C18545e c18545e = new C18545e(Button$$serializer.INSTANCE);
        C18566o0 c18566o0 = C18566o0.f59891a;
        $childSerializers = new InterfaceC10091c[]{null, interfaceC10091cSerializer, null, null, null, null, null, c18545e, new C18516E(c18566o0, c18566o0), null, PayloadType.INSTANCE.serializer()};
    }

    public Payload() {
        this(0, (NotificationType) null, (String) null, (String) null, (String) null, (AbstractC18817l) null, false, (List) null, (HashMap) null, (String) null, (PayloadType) null, 2047, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self(Payload self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.version != 0) {
            output.mo3433Y(0, self.version, serialDesc);
        }
        if (output.mo24452u0(serialDesc) || self.category != null) {
            output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.category);
        }
        if (output.mo24452u0(serialDesc) || self.title != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.title);
        }
        if (output.mo24452u0(serialDesc) || self.text != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.text);
        }
        if (output.mo24452u0(serialDesc) || self.artworkUrl != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.artworkUrl);
        }
        if (output.mo24452u0(serialDesc) || self.notificationMetrics != null) {
            output.mo3434Z(serialDesc, 5, C18819n.f60492a, self.notificationMetrics);
        }
        if (output.mo24452u0(serialDesc) || self.isExplicit) {
            output.mo3462y(serialDesc, 6, self.isExplicit);
        }
        if (output.mo24452u0(serialDesc) || self.buttons != null) {
            output.mo3434Z(serialDesc, 7, interfaceC10091cArr[7], self.buttons);
        }
        if (output.mo24452u0(serialDesc) || self.additionalProperties != null) {
            output.mo3434Z(serialDesc, 8, interfaceC10091cArr[8], self.additionalProperties);
        }
        if (output.mo24452u0(serialDesc) || self.notAfter != null) {
            output.mo3434Z(serialDesc, 9, C18566o0.f59891a, self.notAfter);
        }
        if (!output.mo24452u0(serialDesc) && self.payloadType == null) {
            return;
        }
        output.mo3434Z(serialDesc, 10, interfaceC10091cArr[10], self.payloadType);
    }

    public final HashMap<String, String> getAdditionalProperties() {
        return this.additionalProperties;
    }

    public final String getArtworkUrl() {
        return this.artworkUrl;
    }

    public final List<Button> getButtons() {
        return this.buttons;
    }

    public final NotificationType getCategory() {
        NotificationType notificationType = this.category;
        return notificationType == null ? NotificationType.OTHER : notificationType;
    }

    public final boolean getIsExplicit() {
        return this.isExplicit;
    }

    public final String getNotAfter() {
        return this.notAfter;
    }

    public final AbstractC18817l getNotificationMetrics() {
        return this.notificationMetrics;
    }

    public final PayloadType getPayloadType() {
        return this.payloadType;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVersion() {
        return this.version;
    }

    public /* synthetic */ Payload(int i10, int i11, NotificationType notificationType, String str, String str2, String str3, AbstractC18817l abstractC18817l, boolean z10, List list, HashMap map, String str4, PayloadType payloadType, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.version = 0;
        } else {
            this.version = i11;
        }
        if ((i10 & 2) == 0) {
            this.category = null;
        } else {
            this.category = notificationType;
        }
        if ((i10 & 4) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i10 & 8) == 0) {
            this.text = null;
        } else {
            this.text = str2;
        }
        if ((i10 & 16) == 0) {
            this.artworkUrl = null;
        } else {
            this.artworkUrl = str3;
        }
        if ((i10 & 32) == 0) {
            this.notificationMetrics = null;
        } else {
            this.notificationMetrics = abstractC18817l;
        }
        if ((i10 & 64) == 0) {
            this.isExplicit = false;
        } else {
            this.isExplicit = z10;
        }
        if ((i10 & 128) == 0) {
            this.buttons = null;
        } else {
            this.buttons = list;
        }
        if ((i10 & 256) == 0) {
            this.additionalProperties = null;
        } else {
            this.additionalProperties = map;
        }
        if ((i10 & 512) == 0) {
            this.notAfter = null;
        } else {
            this.notAfter = str4;
        }
        if ((i10 & 1024) == 0) {
            this.payloadType = null;
        } else {
            this.payloadType = payloadType;
        }
    }

    public Payload(int i10, NotificationType notificationType, String str, String str2, String str3, AbstractC18817l abstractC18817l, boolean z10, List<Button> list, HashMap<String, String> map, String str4, PayloadType payloadType) {
        this.version = i10;
        this.category = notificationType;
        this.title = str;
        this.text = str2;
        this.artworkUrl = str3;
        this.notificationMetrics = abstractC18817l;
        this.isExplicit = z10;
        this.buttons = list;
        this.additionalProperties = map;
        this.notAfter = str4;
        this.payloadType = payloadType;
    }

    public /* synthetic */ Payload(int i10, NotificationType notificationType, String str, String str2, String str3, AbstractC18817l abstractC18817l, boolean z10, List list, HashMap map, String str4, PayloadType payloadType, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : notificationType, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : abstractC18817l, (i11 & 64) != 0 ? false : z10, (i11 & 128) != 0 ? null : list, (i11 & 256) != 0 ? null : map, (i11 & 512) != 0 ? null : str4, (i11 & 1024) != 0 ? null : payloadType);
    }

    public static /* synthetic */ void getNotificationMetrics$annotations() {
    }
}
