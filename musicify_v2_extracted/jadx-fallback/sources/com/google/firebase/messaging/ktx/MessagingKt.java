package com.google.firebase.messaging.ktx;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0004\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0015\u0010\r\u001a\u00020\n*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"", "to", "Lkotlin/Function1;", "Lcom/google/firebase/messaging/RemoteMessage$Builder;", "", "init", "Lcom/google/firebase/messaging/RemoteMessage;", "remoteMessage", "(Ljava/lang/String;Loi/l;)Lcom/google/firebase/messaging/RemoteMessage;", "LWg/a;", "Lcom/google/firebase/messaging/FirebaseMessaging;", "getMessaging", "(LWg/a;)Lcom/google/firebase/messaging/FirebaseMessaging;", "messaging", "com.google.firebase-firebase-messaging"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MessagingKt {
    public static final com.google.firebase.messaging.FirebaseMessaging getMessaging(Wg.a r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.google.firebase.messaging.FirebaseMessaging r1 = com.google.firebase.messaging.FirebaseMessaging.getInstance()
            java.lang.String r0 = "getInstance()"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @p020ai.InterfaceC2824d
    public static final com.google.firebase.messaging.RemoteMessage remoteMessage(java.lang.String r1, p308oi.l<? super com.google.firebase.messaging.RemoteMessage.Builder, kotlin.Unit> r2) {
            java.lang.String r0 = "to"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "init"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.firebase.messaging.RemoteMessage$Builder r0 = new com.google.firebase.messaging.RemoteMessage$Builder
            r0.<init>(r1)
            r2.invoke(r0)
            com.google.firebase.messaging.RemoteMessage r1 = r0.build()
            java.lang.String r2 = "builder.build()"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }
}
