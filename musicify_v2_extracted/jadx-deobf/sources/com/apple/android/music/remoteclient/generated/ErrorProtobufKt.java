package com.apple.android.music.remoteclient.generated;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ErrorProtobufKt {
    public static final ErrorProtobufKt INSTANCE = new ErrorProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002@AB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ'\u0010\u001a\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001b\u0010\u0019J-\u0010!\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J.\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001dH\u0087\n¢\u0006\u0004\b\"\u0010 J0\u0010'\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015H\u0007¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R$\u00101\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020,8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00106\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020#8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00109\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020,8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u0010.\"\u0004\b8\u00100R$\u0010<\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020,8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010.\"\u0004\b;\u00100R\u001d\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006B"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;", "", "clearDomain", "()V", "", "hasDomain", "()Z", "clearCode", "hasCode", "clearLocalizedDescription", "hasLocalizedDescription", "clearLocalizedFailureReason", "hasLocalizedFailureReason", "Ldh/a;", "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$UnderlyingErrorsProxy;", "value", "addUnderlyingErrors", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V", "add", "plusAssignUnderlyingErrors", "plusAssign", "", "values", "addAllUnderlyingErrors", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllUnderlyingErrors", "", "index", "setUnderlyingErrors", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V", "set", "clearUnderlyingErrors", "(Ldh/a;)V", "clear", "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;", "", "getDomain", "()Ljava/lang/String;", "setDomain", "(Ljava/lang/String;)V", "domain", "getCode", "()I", "setCode", "(I)V", "code", "getLocalizedDescription", "setLocalizedDescription", "localizedDescription", "getLocalizedFailureReason", "setLocalizedFailureReason", "localizedFailureReason", "getUnderlyingErrors", "()Ldh/a;", "underlyingErrors", "Companion", "UnderlyingErrorsProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final ErrorProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(ErrorProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ErrorProtobufKt$Dsl$UnderlyingErrorsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class UnderlyingErrorsProxy extends AbstractC18156b {
            private UnderlyingErrorsProxy() {
            }
        }

        public /* synthetic */ Dsl(ErrorProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ ErrorProtobuf _build() {
            ErrorProtobuf errorProtobufBuild = this._builder.build();
            C19981l.m26524f(errorProtobufBuild, "build(...)");
            return errorProtobufBuild;
        }

        public final /* synthetic */ void addAllUnderlyingErrors(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllUnderlyingErrors(values);
        }

        public final /* synthetic */ void addUnderlyingErrors(C18155a c18155a, ErrorProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addUnderlyingErrors(value);
        }

        public final void clearCode() {
            this._builder.clearCode();
        }

        public final void clearDomain() {
            this._builder.clearDomain();
        }

        public final void clearLocalizedDescription() {
            this._builder.clearLocalizedDescription();
        }

        public final void clearLocalizedFailureReason() {
            this._builder.clearLocalizedFailureReason();
        }

        public final /* synthetic */ void clearUnderlyingErrors(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearUnderlyingErrors();
        }

        public final int getCode() {
            return this._builder.getCode();
        }

        public final String getDomain() {
            String domain = this._builder.getDomain();
            C19981l.m26524f(domain, "getDomain(...)");
            return domain;
        }

        public final String getLocalizedDescription() {
            String localizedDescription = this._builder.getLocalizedDescription();
            C19981l.m26524f(localizedDescription, "getLocalizedDescription(...)");
            return localizedDescription;
        }

        public final String getLocalizedFailureReason() {
            String localizedFailureReason = this._builder.getLocalizedFailureReason();
            C19981l.m26524f(localizedFailureReason, "getLocalizedFailureReason(...)");
            return localizedFailureReason;
        }

        public final /* synthetic */ C18155a getUnderlyingErrors() {
            List<ErrorProtobuf> underlyingErrorsList = this._builder.getUnderlyingErrorsList();
            C19981l.m26524f(underlyingErrorsList, "getUnderlyingErrorsList(...)");
            return new C18155a(underlyingErrorsList);
        }

        public final boolean hasCode() {
            return this._builder.hasCode();
        }

        public final boolean hasDomain() {
            return this._builder.hasDomain();
        }

        public final boolean hasLocalizedDescription() {
            return this._builder.hasLocalizedDescription();
        }

        public final boolean hasLocalizedFailureReason() {
            return this._builder.hasLocalizedFailureReason();
        }

        public final /* synthetic */ void plusAssignAllUnderlyingErrors(C18155a<ErrorProtobuf, UnderlyingErrorsProxy> c18155a, Iterable<ErrorProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllUnderlyingErrors(c18155a, values);
        }

        public final /* synthetic */ void plusAssignUnderlyingErrors(C18155a<ErrorProtobuf, UnderlyingErrorsProxy> c18155a, ErrorProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addUnderlyingErrors(c18155a, value);
        }

        public final void setCode(int i10) {
            this._builder.setCode(i10);
        }

        public final void setDomain(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setDomain(value);
        }

        public final void setLocalizedDescription(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setLocalizedDescription(value);
        }

        public final void setLocalizedFailureReason(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setLocalizedFailureReason(value);
        }

        public final /* synthetic */ void setUnderlyingErrors(C18155a c18155a, int i10, ErrorProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setUnderlyingErrors(i10, value);
        }

        private Dsl(ErrorProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private ErrorProtobufKt() {
    }
}
