package com.google.firebase.messaging.ktx;

import ai.InterfaceC8527d;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.RemoteMessage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p474Wg.C7481a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0004\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0015\u0010\r\u001a\u00020\n*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, m26487d2 = {"", "to", "Lkotlin/Function1;", "Lcom/google/firebase/messaging/RemoteMessage$Builder;", "", "init", "Lcom/google/firebase/messaging/RemoteMessage;", "remoteMessage", "(Ljava/lang/String;Loi/l;)Lcom/google/firebase/messaging/RemoteMessage;", "LWg/a;", "Lcom/google/firebase/messaging/FirebaseMessaging;", "getMessaging", "(LWg/a;)Lcom/google/firebase/messaging/FirebaseMessaging;", "messaging", "com.google.firebase-firebase-messaging"}, m26488k = 2, m26489mv = {1, 8, 0}, m26491xi = 48)
public final class MessagingKt {
    public static final FirebaseMessaging getMessaging(C7481a c7481a) {
        C19981l.m26525g(c7481a, "<this>");
        FirebaseMessaging firebaseMessaging = FirebaseMessaging.getInstance();
        C19981l.m26524f(firebaseMessaging, "getInstance()");
        return firebaseMessaging;
    }

    @InterfaceC8527d
    public static final RemoteMessage remoteMessage(String to, InterfaceC21233l<? super RemoteMessage.Builder, Unit> init) {
        C19981l.m26525g(to, "to");
        C19981l.m26525g(init, "init");
        RemoteMessage.Builder builder = new RemoteMessage.Builder(to);
        init.invoke(builder);
        RemoteMessage remoteMessageBuild = builder.build();
        C19981l.m26524f(remoteMessageBuild, "builder.build()");
        return remoteMessageBuild;
    }
}
