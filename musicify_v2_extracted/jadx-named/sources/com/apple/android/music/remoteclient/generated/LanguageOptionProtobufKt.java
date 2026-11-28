package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.protobuf.InterfaceC18020w0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LanguageOptionProtobufKt {
    public static final LanguageOptionProtobufKt INSTANCE = new LanguageOptionProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\"\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002@AB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0087\n¢\u0006\u0004\b\u001f\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0007¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u000bJ\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010\u000eJ\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u000bJ\r\u0010+\u001a\u00020\f¢\u0006\u0004\b+\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R$\u00101\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020 8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00106\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001d\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00118F¢\u0006\u0006\u001a\u0004\b7\u00108R$\u0010<\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u00103\"\u0004\b;\u00105R$\u0010?\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u00103\"\u0004\b>\u00105¨\u0006B"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;", "", "clearType", "()V", "", "hasType", "()Z", "clearLanguageTag", "hasLanguageTag", "Ldh/a;", "", "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufKt$Dsl$CharacteristicsProxy;", "value", "addCharacteristics", "(Ldh/a;Ljava/lang/String;)V", "add", "plusAssignCharacteristics", "plusAssign", "", "values", "addAllCharacteristics", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllCharacteristics", "", "index", "setCharacteristics", "(Ldh/a;ILjava/lang/String;)V", "set", "clearCharacteristics", "(Ldh/a;)V", "clear", "clearDisplayName", "hasDisplayName", "clearIdentifier", "hasIdentifier", "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;", "getType", "()I", "setType", "(I)V", "type", "getLanguageTag", "()Ljava/lang/String;", "setLanguageTag", "(Ljava/lang/String;)V", "languageTag", "getCharacteristics", "()Ldh/a;", "characteristics", "getDisplayName", "setDisplayName", PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, "getIdentifier", "setIdentifier", AMSStableIdentifier.COLUMN_IDENTIFIER, "Companion", "CharacteristicsProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final LanguageOptionProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufKt$Dsl$CharacteristicsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class CharacteristicsProxy extends AbstractC18156b {
            private CharacteristicsProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(LanguageOptionProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(LanguageOptionProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ LanguageOptionProtobuf _build() {
            LanguageOptionProtobuf languageOptionProtobufBuild = this._builder.build();
            C19981l.m26524f(languageOptionProtobufBuild, "build(...)");
            return languageOptionProtobufBuild;
        }

        public final /* synthetic */ void addAllCharacteristics(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllCharacteristics(values);
        }

        public final /* synthetic */ void addCharacteristics(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addCharacteristics(value);
        }

        public final /* synthetic */ void clearCharacteristics(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearCharacteristics();
        }

        public final void clearDisplayName() {
            this._builder.clearDisplayName();
        }

        public final void clearIdentifier() {
            this._builder.clearIdentifier();
        }

        public final void clearLanguageTag() {
            this._builder.clearLanguageTag();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final /* synthetic */ C18155a getCharacteristics() {
            InterfaceC18020w0 characteristicsList = this._builder.getCharacteristicsList();
            C19981l.m26524f(characteristicsList, "getCharacteristicsList(...)");
            return new C18155a(characteristicsList);
        }

        public final String getDisplayName() {
            String displayName = this._builder.getDisplayName();
            C19981l.m26524f(displayName, "getDisplayName(...)");
            return displayName;
        }

        public final String getIdentifier() {
            String identifier = this._builder.getIdentifier();
            C19981l.m26524f(identifier, "getIdentifier(...)");
            return identifier;
        }

        public final String getLanguageTag() {
            String languageTag = this._builder.getLanguageTag();
            C19981l.m26524f(languageTag, "getLanguageTag(...)");
            return languageTag;
        }

        public final int getType() {
            return this._builder.getType();
        }

        public final boolean hasDisplayName() {
            return this._builder.hasDisplayName();
        }

        public final boolean hasIdentifier() {
            return this._builder.hasIdentifier();
        }

        public final boolean hasLanguageTag() {
            return this._builder.hasLanguageTag();
        }

        public final boolean hasType() {
            return this._builder.hasType();
        }

        public final /* synthetic */ void plusAssignAllCharacteristics(C18155a<String, CharacteristicsProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllCharacteristics(c18155a, values);
        }

        public final /* synthetic */ void plusAssignCharacteristics(C18155a<String, CharacteristicsProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addCharacteristics(c18155a, value);
        }

        public final /* synthetic */ void setCharacteristics(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setCharacteristics(i10, value);
        }

        public final void setDisplayName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setDisplayName(value);
        }

        public final void setIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setIdentifier(value);
        }

        public final void setLanguageTag(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setLanguageTag(value);
        }

        public final void setType(int i10) {
            this._builder.setType(i10);
        }

        private Dsl(LanguageOptionProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private LanguageOptionProtobufKt() {
    }
}
