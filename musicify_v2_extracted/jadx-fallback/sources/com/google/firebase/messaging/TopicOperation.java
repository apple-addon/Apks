package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class TopicOperation {
    private static final java.lang.String OLD_TOPIC_PREFIX = "/topics/";
    static final java.lang.String OPERATION_PAIR_DIVIDER = "!";
    private static final java.lang.String TOPIC_NAME_PATTERN = "[a-zA-Z0-9-_.~%]{1,900}";
    private static final java.util.regex.Pattern TOPIC_NAME_REGEXP = null;
    private final java.lang.String operation;
    private final java.lang.String serializedString;
    private final java.lang.String topic;

    static {
            java.lang.String r0 = "[a-zA-Z0-9-_.~%]{1,900}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.firebase.messaging.TopicOperation.TOPIC_NAME_REGEXP = r0
            return
    }

    private TopicOperation(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = normalizeTopicOrThrow(r3, r2)
            r1.topic = r0
            r1.operation = r2
            java.lang.String r0 = "!"
            java.lang.String r2 = J3.C1334e.a(r2, r0, r3)
            r1.serializedString = r2
            return
    }

    public static com.google.firebase.messaging.TopicOperation from(java.lang.String r3) {
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.lang.String r0 = "!"
            r2 = -1
            java.lang.String[] r3 = r3.split(r0, r2)
            int r0 = r3.length
            r2 = 2
            if (r0 == r2) goto L14
            return r1
        L14:
            com.google.firebase.messaging.TopicOperation r0 = new com.google.firebase.messaging.TopicOperation
            r1 = 0
            r1 = r3[r1]
            r2 = 1
            r3 = r3[r2]
            r0.<init>(r1, r3)
            return r0
    }

    private static java.lang.String normalizeTopicOrThrow(java.lang.String r2, java.lang.String r3) {
            if (r2 == 0) goto L1f
            java.lang.String r0 = "/topics/"
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L1f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = "."
            r0.append(r3)
            r3 = 8
            java.lang.String r2 = r2.substring(r3)
        L1f:
            if (r2 == 0) goto L2e
            java.util.regex.Pattern r3 = com.google.firebase.messaging.TopicOperation.TOPIC_NAME_REGEXP
            java.util.regex.Matcher r3 = r3.matcher(r2)
            boolean r3 = r3.matches()
            if (r3 == 0) goto L2e
            return r2
        L2e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Invalid topic name: "
            java.lang.String r1 = " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            r3.<init>(r2)
            throw r3
    }

    public static com.google.firebase.messaging.TopicOperation subscribe(java.lang.String r2) {
            com.google.firebase.messaging.TopicOperation r0 = new com.google.firebase.messaging.TopicOperation
            java.lang.String r1 = "S"
            r0.<init>(r1, r2)
            return r0
    }

    public static com.google.firebase.messaging.TopicOperation unsubscribe(java.lang.String r2) {
            com.google.firebase.messaging.TopicOperation r0 = new com.google.firebase.messaging.TopicOperation
            java.lang.String r1 = "U"
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof com.google.firebase.messaging.TopicOperation
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.firebase.messaging.TopicOperation r4 = (com.google.firebase.messaging.TopicOperation) r4
            java.lang.String r0 = r3.topic
            java.lang.String r2 = r4.topic
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L1e
            java.lang.String r3 = r3.operation
            java.lang.String r4 = r4.operation
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L1e
            r3 = 1
            return r3
        L1e:
            return r1
    }

    public java.lang.String getOperation() {
            r0 = this;
            java.lang.String r0 = r0.operation
            return r0
    }

    public java.lang.String getTopic() {
            r0 = this;
            java.lang.String r0 = r0.topic
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.operation
            java.lang.String r1 = r1.topic
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    public java.lang.String serialize() {
            r0 = this;
            java.lang.String r0 = r0.serializedString
            return r0
    }
}
