package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.InterfaceC18020w0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NotificationMessageProtobufKt {
    public static final NotificationMessageProtobufKt INSTANCE = new NotificationMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 =2\u00020\u0001:\u0004=>?@B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\f\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\f\u001a\u00020!H\u0087\n¢\u0006\u0004\b%\u0010$J-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020!0\u0013H\u0007¢\u0006\u0004\b&\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020!0\u0013H\u0087\n¢\u0006\u0004\b'\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020!H\u0087\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\tH\u0007¢\u0006\u0004\b*\u0010\u001fJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t2\u0006\u0010\f\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.J(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t2\u0006\u0010\f\u001a\u00020+H\u0087\n¢\u0006\u0004\b/\u0010.J-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020+0\u0013H\u0007¢\u0006\u0004\b0\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020+0\u0013H\u0087\n¢\u0006\u0004\b1\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020+H\u0087\u0002¢\u0006\u0004\b2\u00103J\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\tH\u0007¢\u0006\u0004\b4\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u001d\u00108\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b6\u00107R\u001d\u0010:\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t8F¢\u0006\u0006\u001a\u0004\b9\u00107R\u001d\u0010<\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\t8F¢\u0006\u0006\u001a\u0004\b;\u00107¨\u0006A"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;", "Ldh/a;", "", "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$NotificationProxy;", "value", "", "addNotification", "(Ldh/a;Ljava/lang/String;)V", "add", "plusAssignNotification", "plusAssign", "", "values", "addAllNotification", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllNotification", "", "index", "setNotification", "(Ldh/a;ILjava/lang/String;)V", "set", "clearNotification", "(Ldh/a;)V", "clear", "Lcom/google/protobuf/h;", "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$UserInfoProxy;", "addUserInfo", "(Ldh/a;Lcom/google/protobuf/h;)V", "plusAssignUserInfo", "addAllUserInfo", "plusAssignAllUserInfo", "setUserInfo", "(Ldh/a;ILcom/google/protobuf/h;)V", "clearUserInfo", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$PlayerPathProxy;", "addPlayerPath", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "plusAssignPlayerPath", "addAllPlayerPath", "plusAssignAllPlayerPath", "setPlayerPath", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "clearPlayerPath", "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;", "getNotification", "()Ldh/a;", "notification", "getUserInfo", "userInfo", "getPlayerPath", "playerPath", "Companion", "NotificationProxy", "UserInfoProxy", "PlayerPathProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final NotificationMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(NotificationMessageProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$NotificationProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class NotificationProxy extends AbstractC18156b {
            private NotificationProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$PlayerPathProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class PlayerPathProxy extends AbstractC18156b {
            private PlayerPathProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl$UserInfoProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class UserInfoProxy extends AbstractC18156b {
            private UserInfoProxy() {
            }
        }

        public /* synthetic */ Dsl(NotificationMessageProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ NotificationMessageProtobuf _build() {
            NotificationMessageProtobuf notificationMessageProtobufBuild = this._builder.build();
            C19981l.m26524f(notificationMessageProtobufBuild, "build(...)");
            return notificationMessageProtobufBuild;
        }

        public final /* synthetic */ void addAllNotification(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllNotification(values);
        }

        public final /* synthetic */ void addAllPlayerPath(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllPlayerPath(values);
        }

        public final /* synthetic */ void addAllUserInfo(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllUserInfo(values);
        }

        public final /* synthetic */ void addNotification(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addNotification(value);
        }

        public final /* synthetic */ void addPlayerPath(C18155a c18155a, NowPlayingPlayerPathProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addPlayerPath(value);
        }

        public final /* synthetic */ void addUserInfo(C18155a c18155a, AbstractC17989h value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addUserInfo(value);
        }

        public final /* synthetic */ void clearNotification(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearNotification();
        }

        public final /* synthetic */ void clearPlayerPath(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearPlayerPath();
        }

        public final /* synthetic */ void clearUserInfo(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearUserInfo();
        }

        public final /* synthetic */ C18155a getNotification() {
            InterfaceC18020w0 notificationList = this._builder.getNotificationList();
            C19981l.m26524f(notificationList, "getNotificationList(...)");
            return new C18155a(notificationList);
        }

        public final /* synthetic */ C18155a getPlayerPath() {
            List<NowPlayingPlayerPathProtobuf> playerPathList = this._builder.getPlayerPathList();
            C19981l.m26524f(playerPathList, "getPlayerPathList(...)");
            return new C18155a(playerPathList);
        }

        public final /* synthetic */ C18155a getUserInfo() {
            List<AbstractC17989h> userInfoList = this._builder.getUserInfoList();
            C19981l.m26524f(userInfoList, "getUserInfoList(...)");
            return new C18155a(userInfoList);
        }

        public final /* synthetic */ void plusAssignAllNotification(C18155a<String, NotificationProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllNotification(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllPlayerPath(C18155a<NowPlayingPlayerPathProtobuf, PlayerPathProxy> c18155a, Iterable<NowPlayingPlayerPathProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllPlayerPath(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllUserInfo(C18155a<AbstractC17989h, UserInfoProxy> c18155a, Iterable<? extends AbstractC17989h> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllUserInfo(c18155a, values);
        }

        public final /* synthetic */ void plusAssignNotification(C18155a<String, NotificationProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addNotification(c18155a, value);
        }

        public final /* synthetic */ void plusAssignPlayerPath(C18155a<NowPlayingPlayerPathProtobuf, PlayerPathProxy> c18155a, NowPlayingPlayerPathProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addPlayerPath(c18155a, value);
        }

        public final /* synthetic */ void plusAssignUserInfo(C18155a<AbstractC17989h, UserInfoProxy> c18155a, AbstractC17989h value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addUserInfo(c18155a, value);
        }

        public final /* synthetic */ void setNotification(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setNotification(i10, value);
        }

        public final /* synthetic */ void setPlayerPath(C18155a c18155a, int i10, NowPlayingPlayerPathProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setPlayerPath(i10, value);
        }

        public final /* synthetic */ void setUserInfo(C18155a c18155a, int i10, AbstractC17989h value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setUserInfo(i10, value);
        }

        private Dsl(NotificationMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private NotificationMessageProtobufKt() {
    }
}
